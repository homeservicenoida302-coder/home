package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.BookingRecord
import com.example.model.CartItem
import com.example.model.CustomerProfile
import com.example.model.PaymentMethod
import com.example.model.ServiceItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "home_service_prefs")

class HomeServiceRepository(private val context: Context) {

  private object Keys {
    val SERVICES_JSON = stringPreferencesKey("services_json_v1")
    val CUSTOMER_PROFILE_JSON = stringPreferencesKey("customer_profile_json_v1")
    val BOOKINGS_JSON = stringPreferencesKey("bookings_json_v1")
  }

  val servicesFlow: Flow<List<ServiceItem>> =
    context.dataStore.data.map { prefs ->
      val raw = prefs[Keys.SERVICES_JSON]
      if (raw.isNullOrBlank()) {
        DefaultServiceCatalog.services
      } else {
        decodeServices(raw).ifEmpty { DefaultServiceCatalog.services }
      }
    }

  val customerProfileFlow: Flow<CustomerProfile?> =
    context.dataStore.data.map { prefs ->
      prefs[Keys.CUSTOMER_PROFILE_JSON]?.let(::decodeProfile)
    }

  val bookingsFlow: Flow<List<BookingRecord>> =
    context.dataStore.data.map { prefs ->
      val raw = prefs[Keys.BOOKINGS_JSON]
      if (raw.isNullOrBlank()) emptyList() else decodeBookings(raw)
    }

  suspend fun saveServices(services: List<ServiceItem>) {
    context.dataStore.edit { prefs -> prefs[Keys.SERVICES_JSON] = encodeServices(services) }
  }

  suspend fun resetServicesToDefault() {
    context.dataStore.edit { prefs -> prefs.remove(Keys.SERVICES_JSON) }
  }

  suspend fun saveCustomerProfile(profile: CustomerProfile) {
    context.dataStore.edit { prefs ->
      prefs[Keys.CUSTOMER_PROFILE_JSON] = encodeProfile(profile)
    }
  }

  suspend fun clearCustomerProfile() {
    context.dataStore.edit { prefs -> prefs.remove(Keys.CUSTOMER_PROFILE_JSON) }
  }

  suspend fun addBooking(record: BookingRecord) {
    context.dataStore.edit { prefs ->
      val existing = prefs[Keys.BOOKINGS_JSON]?.let(::decodeBookings).orEmpty()
      val updated = listOf(record) + existing.take(19)
      prefs[Keys.BOOKINGS_JSON] = encodeBookings(updated)
    }
  }

  private fun encodeServices(list: List<ServiceItem>): String {
    val arr = JSONArray()
    list.forEach { s ->
      arr.put(
        JSONObject().apply {
          put("id", s.id)
          put("categoryId", s.categoryId)
          put("title", s.title)
          put("price", s.price)
          put("mrp", s.mrp)
          put("duration", s.duration)
          put("bullets", JSONArray(s.bullets))
          put("inclusions", JSONArray(s.inclusions))
          put("exclusions", JSONArray(s.exclusions))
          put("imageUrl", s.imageUrl)
          put("fallbackKey", s.fallbackKey)
          put("badgeLabel", s.badgeLabel ?: "")
        }
      )
    }
    return arr.toString()
  }

  private fun decodeServices(raw: String): List<ServiceItem> =
    runCatching {
        val arr = JSONArray(raw)
        buildList {
          for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            add(
              ServiceItem(
                id = o.getString("id"),
                categoryId = o.getString("categoryId"),
                title = o.getString("title"),
                price = o.getInt("price"),
                mrp = o.getInt("mrp"),
                duration = o.optString("duration", "45 mins"),
                bullets = o.optJSONArray("bullets").toStringList(),
                inclusions = o.optJSONArray("inclusions").toStringList(),
                exclusions = o.optJSONArray("exclusions").toStringList(),
                imageUrl = o.optString("imageUrl", ""),
                fallbackKey = o.optString("fallbackKey", "kitchen"),
                badgeLabel = o.optString("badgeLabel", "").ifBlank { null },
              )
            )
          }
        }
      }
      .getOrDefault(emptyList())

  private fun encodeProfile(p: CustomerProfile): String =
    JSONObject()
      .apply {
        put("fullName", p.fullName)
        put("phone", p.phone)
        put("noidaSector", p.noidaSector)
        put("addressLine", p.addressLine)
      }
      .toString()

  private fun decodeProfile(raw: String): CustomerProfile? =
    runCatching {
        val o = JSONObject(raw)
        CustomerProfile(
          fullName = o.getString("fullName"),
          phone = o.getString("phone"),
          noidaSector = o.optString("noidaSector", BrandInfo.noidaSectors.first()),
          addressLine = o.optString("addressLine", ""),
        )
      }
      .getOrNull()

  private fun encodeBookings(list: List<BookingRecord>): String {
    val arr = JSONArray()
    list.forEach { b ->
      arr.put(
        JSONObject().apply {
          put("bookingId", b.bookingId)
          put("customerName", b.customerName)
          put("phone", b.phone)
          put("noidaSector", b.noidaSector)
          put("fullAddress", b.fullAddress)
          put("preferredDate", b.preferredDate)
          put("timeSlot", b.timeSlot)
          put("paymentMethod", b.paymentMethod.name)
          put("totalMrp", b.totalMrp)
          put("totalPayable", b.totalPayable)
          put("totalSavings", b.totalSavings)
          put("createdAtLabel", b.createdAtLabel)
          val itemsArr = JSONArray()
          b.items.forEach { ci ->
            itemsArr.put(
              JSONObject().apply {
                put("id", ci.service.id)
                put("categoryId", ci.service.categoryId)
                put("title", ci.service.title)
                put("price", ci.service.price)
                put("mrp", ci.service.mrp)
                put("quantity", ci.quantity)
              }
            )
          }
          put("items", itemsArr)
        }
      )
    }
    return arr.toString()
  }

  private fun decodeBookings(raw: String): List<BookingRecord> =
    runCatching {
        val arr = JSONArray(raw)
        buildList {
          for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val itemsArr = o.optJSONArray("items") ?: JSONArray()
            val cartItems = buildList {
              for (j in 0 until itemsArr.length()) {
                val io = itemsArr.getJSONObject(j)
                add(
                  CartItem(
                    service =
                      ServiceItem(
                        id = io.getString("id"),
                        categoryId = io.optString("categoryId", "kitchen_cleaning"),
                        title = io.getString("title"),
                        price = io.getInt("price"),
                        mrp = io.getInt("mrp"),
                        duration = "45 mins",
                        bullets = emptyList(),
                        inclusions = emptyList(),
                        exclusions = emptyList(),
                      ),
                    quantity = io.getInt("quantity"),
                  )
                )
              }
            }
            add(
              BookingRecord(
                bookingId = o.getString("bookingId"),
                customerName = o.getString("customerName"),
                phone = o.getString("phone"),
                noidaSector = o.getString("noidaSector"),
                fullAddress = o.getString("fullAddress"),
                preferredDate = o.getString("preferredDate"),
                timeSlot = o.getString("timeSlot"),
                paymentMethod =
                  runCatching { PaymentMethod.valueOf(o.getString("paymentMethod")) }
                    .getOrDefault(PaymentMethod.PAY_AFTER_SERVICE),
                items = cartItems,
                totalMrp = o.getInt("totalMrp"),
                totalPayable = o.getInt("totalPayable"),
                totalSavings = o.getInt("totalSavings"),
                createdAtLabel = o.optString("createdAtLabel", ""),
              )
            )
          }
        }
      }
      .getOrDefault(emptyList())

  private fun JSONArray?.toStringList(): List<String> {
    if (this == null) return emptyList()
    return buildList {
      for (i in 0 until length()) {
        val item = optString(i)
        if (item.isNotBlank()) add(item)
      }
    }
  }
}
