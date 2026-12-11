package com.example.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.BrandInfo
import com.example.data.DefaultServiceCatalog
import com.example.data.HomeServiceRepository
import com.example.model.BookingRecord
import com.example.model.CartItem
import com.example.model.CustomerProfile
import com.example.model.PaymentMethod
import com.example.model.ServiceCategory
import com.example.model.ServiceItem
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import kotlin.random.Random
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HomeServiceUiState(
  val services: List<ServiceItem> = DefaultServiceCatalog.services,
  val selectedCategory: ServiceCategory? = null,
  val searchQuery: String = "",
  val cartQuantities: Map<String, Int> = emptyMap(),
  val customerProfile: CustomerProfile? = null,
  val bookings: List<BookingRecord> = emptyList(),
  val activeServiceDetail: ServiceItem? = null,
  val showCleaningHubModal: Boolean = false,
  val showCartSheet: Boolean = false,
  val showCheckoutSheet: Boolean = false,
  val directBookItem: ServiceItem? = null,
  val activeBookingReceipt: BookingRecord? = null,
  val showLoginModal: Boolean = false,
  val showAdminModal: Boolean = false,
  val isAdminUnlocked: Boolean = false,
) {
  val cartItems: List<CartItem>
    get() =
      cartQuantities.entries.mapNotNull { (id, qty) ->
        val svc = services.firstOrNull { it.id == id }
        if (svc != null && qty > 0) CartItem(svc, qty) else null
      }

  val cartCount: Int
    get() = cartItems.sumOf { it.quantity }

  val cartTotalPayable: Int
    get() = cartItems.sumOf { it.lineTotal }

  val cartTotalMrp: Int
    get() = cartItems.sumOf { it.lineMrp }

  val cartTotalSavings: Int
    get() = cartItems.sumOf { it.lineSavings }

  val searchResults: List<ServiceItem>
    get() {
      val q = searchQuery.trim().lowercase(Locale.getDefault())
      if (q.isEmpty()) return emptyList()
      return services.filter { svc ->
        svc.title.lowercase(Locale.getDefault()).contains(q) ||
          svc.bullets.any { it.lowercase(Locale.getDefault()).contains(q) } ||
          ServiceCategory.fromId(svc.categoryId).displayName.lowercase(Locale.getDefault()).contains(q)
      }
    }
}

private data class TransientUiState(
  val selectedCategory: ServiceCategory? = null,
  val searchQuery: String = "",
  val cartQuantities: Map<String, Int> = emptyMap(),
  val activeServiceDetail: ServiceItem? = null,
  val showCleaningHubModal: Boolean = false,
  val showCartSheet: Boolean = false,
  val showCheckoutSheet: Boolean = false,
  val directBookItem: ServiceItem? = null,
  val activeBookingReceipt: BookingRecord? = null,
  val showLoginModal: Boolean = false,
  val showAdminModal: Boolean = false,
  val isAdminUnlocked: Boolean = false,
)

class HomeServiceViewModel(application: Application) : AndroidViewModel(application) {

  private val repository = HomeServiceRepository(application.applicationContext)
  private val transient = MutableStateFlow(TransientUiState())

  val uiState: StateFlow<HomeServiceUiState> =
    combine(
        repository.servicesFlow,
        repository.customerProfileFlow,
        repository.bookingsFlow,
        transient,
      ) { services, profile, bookings, t ->
        HomeServiceUiState(
          services = services,
          selectedCategory = t.selectedCategory,
          searchQuery = t.searchQuery,
          cartQuantities = t.cartQuantities,
          customerProfile = profile,
          bookings = bookings,
          activeServiceDetail = t.activeServiceDetail,
          showCleaningHubModal = t.showCleaningHubModal,
          showCartSheet = t.showCartSheet,
          showCheckoutSheet = t.showCheckoutSheet,
          directBookItem = t.directBookItem,
          activeBookingReceipt = t.activeBookingReceipt,
          showLoginModal = t.showLoginModal,
          showAdminModal = t.showAdminModal,
          isAdminUnlocked = t.isAdminUnlocked,
        )
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HomeServiceUiState(),
      )

  fun onSearchQueryChange(query: String) {
    transient.update { it.copy(searchQuery = query) }
  }

  fun openCategory(category: ServiceCategory) {
    transient.update {
      it.copy(
        selectedCategory = category,
        showCleaningHubModal = false,
        searchQuery = "",
      )
    }
  }

  fun navigateHome() {
    transient.update { it.copy(selectedCategory = null) }
  }

  fun openCleaningHub() {
    transient.update { it.copy(showCleaningHubModal = true) }
  }

  fun closeCleaningHub() {
    transient.update { it.copy(showCleaningHubModal = false) }
  }

  fun openServiceDetail(service: ServiceItem) {
    transient.update { it.copy(activeServiceDetail = service) }
  }

  fun closeServiceDetail() {
    transient.update { it.copy(activeServiceDetail = null) }
  }

  fun addToCart(serviceId: String) {
    transient.update { state ->
      val current = state.cartQuantities[serviceId] ?: 0
      val updated = state.cartQuantities.toMutableMap().apply { put(serviceId, current + 1) }
      state.copy(cartQuantities = updated)
    }
  }

  fun incrementCart(serviceId: String) = addToCart(serviceId)

  fun decrementCart(serviceId: String) {
    transient.update { state ->
      val current = state.cartQuantities[serviceId] ?: 0
      val updated = state.cartQuantities.toMutableMap()
      if (current <= 1) updated.remove(serviceId) else updated[serviceId] = current - 1
      state.copy(cartQuantities = updated)
    }
  }

  fun openCartSheet() {
    transient.update { it.copy(showCartSheet = true) }
  }

  fun closeCartSheet() {
    transient.update { it.copy(showCartSheet = false) }
  }

  fun startDirectBook(service: ServiceItem) {
    transient.update {
      it.copy(
        directBookItem = service,
        showCheckoutSheet = true,
        activeServiceDetail = null,
        showCartSheet = false,
      )
    }
  }

  fun startCartCheckout() {
    transient.update {
      it.copy(
        directBookItem = null,
        showCheckoutSheet = true,
        showCartSheet = false,
      )
    }
  }

  fun closeCheckoutSheet() {
    transient.update { it.copy(showCheckoutSheet = false, directBookItem = null) }
  }

  fun closeReceipt() {
    transient.update { it.copy(activeBookingReceipt = null) }
  }

  fun openReceipt(record: BookingRecord) {
    transient.update { it.copy(activeBookingReceipt = record, showLoginModal = false) }
  }

  fun openLoginModal() {
    transient.update { it.copy(showLoginModal = true) }
  }

  fun closeLoginModal() {
    transient.update { it.copy(showLoginModal = false) }
  }

  fun saveCustomerProfile(profile: CustomerProfile) {
    viewModelScope.launch {
      repository.saveCustomerProfile(profile)
      transient.update { it.copy(showLoginModal = false) }
    }
  }

  fun logoutCustomer() {
    viewModelScope.launch { repository.clearCustomerProfile() }
  }

  fun openAdminModal() {
    transient.update { it.copy(showAdminModal = true) }
  }

  fun closeAdminModal() {
    transient.update { it.copy(showAdminModal = false) }
  }

  fun verifyAdminPin(pin: String): Boolean {
    val ok = pin.trim() == BrandInfo.ADMIN_PIN
    if (ok) {
      transient.update { it.copy(isAdminUnlocked = true) }
    }
    return ok
  }

  fun lockAdmin() {
    transient.update { it.copy(isAdminUnlocked = false) }
  }

  fun validateNoidaAddress(sector: String, address: String): String? {
    if (sector.isBlank() || !sector.contains("Noida", ignoreCase = true)) {
      return "Services are strictly available ONLY in Noida, UP. Please select a Noida sector."
    }
    val lower = address.trim().lowercase(Locale.getDefault())
    if (lower.length < 6) {
      return "Please enter your complete Noida House/Flat No., Tower/Street & Landmark."
    }
    val blockedCities =
      listOf("delhi", "gurgaon", "gurugram", "faridabad", "ghaziabad", "kanpur", "lucknow", "mumbai")
    val mentionsOtherCity =
      blockedCities.any { city -> lower.contains(city) && !lower.contains("noida") }
    if (mentionsOtherCity) {
      return "Sorry! Service is available ONLY within Noida, Uttar Pradesh."
    }
    return null
  }

  fun confirmBooking(
    customerName: String,
    phone: String,
    noidaSector: String,
    fullAddress: String,
    preferredDate: String,
    timeSlot: String,
    paymentMethod: PaymentMethod,
  ): BookingRecord {
    val state = uiState.value
    val itemsToBook =
      if (state.directBookItem != null) {
        listOf(CartItem(state.directBookItem, 1))
      } else {
        state.cartItems
      }
    val totalMrp = itemsToBook.sumOf { it.lineMrp }
    val totalPayable = itemsToBook.sumOf { it.lineTotal }
    val totalSavings = itemsToBook.sumOf { it.lineSavings }
    val idSuffix = Random.nextInt(1000, 9999)
    val nowLabel = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date())
    val record =
      BookingRecord(
        bookingId = "HS-NOIDA-$idSuffix",
        customerName = customerName.trim(),
        phone = phone.trim(),
        noidaSector = noidaSector,
        fullAddress = fullAddress.trim(),
        preferredDate = preferredDate,
        timeSlot = timeSlot,
        paymentMethod = paymentMethod,
        items = itemsToBook,
        totalMrp = totalMrp,
        totalPayable = totalPayable,
        totalSavings = totalSavings,
        createdAtLabel = nowLabel,
      )

    viewModelScope.launch {
      repository.addBooking(record)
      if (state.customerProfile == null) {
        repository.saveCustomerProfile(
          CustomerProfile(
            fullName = record.customerName,
            phone = record.phone,
            noidaSector = record.noidaSector,
            addressLine = record.fullAddress,
          )
        )
      }
    }

    transient.update {
      it.copy(
        cartQuantities = if (state.directBookItem == null) emptyMap() else it.cartQuantities,
        directBookItem = null,
        showCheckoutSheet = false,
        activeBookingReceipt = record,
      )
    }
    return record
  }

  fun buildWhatsAppBookingUri(record: BookingRecord): String {
    val itemsText =
      record.items.joinToString("\n") { "• ${it.service.title} x${it.quantity} — ₹${it.lineTotal}" }
    val message =
      """
      *New Booking - Home Service (Noida)*
      Booking ID: ${record.bookingId}
      Customer: ${record.customerName}
      Mobile: ${record.phone}
      Address: ${record.fullAddress}, ${record.noidaSector}
      Date & Slot: ${record.preferredDate} | ${record.timeSlot}
      Payment: ${record.paymentMethod.title}

      *Booked Services:*
      $itemsText

      Total Payable: ₹${record.totalPayable} (Saved ₹${record.totalSavings})
      """.trimIndent()
    return "${BrandInfo.WHATSAPP_BASE}?text=${Uri.encode(message)}"
  }

  // ==================== ADMIN SERVICE & PRICE CRUD ====================

  fun updateService(updated: ServiceItem) {
    val current = uiState.value.services.toMutableList()
    val idx = current.indexOfFirst { it.id == updated.id }
    if (idx >= 0) {
      current[idx] = updated
      viewModelScope.launch { repository.saveServices(current) }
    }
  }

  fun addNewService(
    categoryId: String,
    title: String,
    price: Int,
    mrp: Int,
    duration: String,
    bullets: List<String>,
    imageUrl: String,
  ) {
    val fallback =
      when (categoryId) {
        ServiceCategory.KITCHEN_CLEANING.id -> "kitchen"
        ServiceCategory.BATHROOM_BALCONY.id -> "bathroom"
        ServiceCategory.SOFA_CARPET_MATTRESS.id -> "upholstery"
        else -> "ac"
      }
    val newItem =
      ServiceItem(
        id = "custom_${System.currentTimeMillis()}",
        categoryId = categoryId,
        title = title.trim(),
        price = price,
        mrp = mrp.coerceAtLeast(price),
        duration = duration.ifBlank { "45 mins" },
        bullets = bullets.ifEmpty { listOf("Verified Noida technician", "30-day service warranty") },
        inclusions = bullets.ifEmpty { listOf("Standard service checklist & inspection") },
        exclusions = listOf("Spare parts or extra material if required"),
        imageUrl = imageUrl.trim(),
        fallbackKey = fallback,
      )
    val updated = listOf(newItem) + uiState.value.services
    viewModelScope.launch { repository.saveServices(updated) }
  }

  fun deleteService(serviceId: String) {
    val updated = uiState.value.services.filterNot { it.id == serviceId }
    transient.update { state ->
      val nextCart = state.cartQuantities.toMutableMap().apply { remove(serviceId) }
      state.copy(cartQuantities = nextCart)
    }
    viewModelScope.launch { repository.saveServices(updated) }
  }

  fun resetDefaultRateChart() {
    viewModelScope.launch { repository.resetServicesToDefault() }
  }

  fun upcomingDates(): List<String> {
    val fmt = SimpleDateFormat("EEE, dd MMM", Locale.getDefault())
    val cal = Calendar.getInstance()
    return List(5) { offset ->
      if (offset > 0) cal.add(Calendar.DAY_OF_YEAR, 1)
      val label = fmt.format(cal.time)
      when (offset) {
        0 -> "Today ($label)"
        1 -> "Tomorrow ($label)"
        else -> label
      }
    }
  }
}
