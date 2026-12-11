package com.example.ui.modals

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.BrandInfo
import com.example.model.BookingRecord
import com.example.model.CartItem
import com.example.model.CustomerProfile
import com.example.model.PaymentMethod
import com.example.ui.components.formatInr
import com.example.ui.components.openExternalUrl
import com.example.ui.components.openPhoneDialer
import com.example.ui.theme.CoolGrayBg
import com.example.ui.theme.DiscountRed
import com.example.ui.theme.DividerSlate
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SlateBody
import com.example.ui.theme.SlateInk
import com.example.ui.theme.SoftBlueTint
import com.example.ui.theme.SoftGreenTint
import com.example.ui.theme.SoftRedTint
import com.example.ui.theme.VibrantBlue
import com.example.ui.theme.WhatsAppGreen

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CheckoutBookingDialog(
  itemsToBook: List<CartItem>,
  customerProfile: CustomerProfile?,
  upcomingDates: List<String>,
  validateNoidaAddress: (String, String) -> String?,
  onConfirmBooking: (
    name: String,
    phone: String,
    sector: String,
    address: String,
    date: String,
    slot: String,
    payment: PaymentMethod,
  ) -> Unit,
  onDismiss: () -> Unit,
) {
  var fullName by remember(customerProfile) { mutableStateOf(customerProfile?.fullName ?: "") }
  var phone by remember(customerProfile) { mutableStateOf(customerProfile?.phone ?: "") }
  var selectedSector by remember(customerProfile) {
    mutableStateOf(customerProfile?.noidaSector ?: BrandInfo.noidaSectors.first())
  }
  var address by remember(customerProfile) { mutableStateOf(customerProfile?.addressLine ?: "") }
  var selectedDate by remember { mutableStateOf(upcomingDates.firstOrNull() ?: "Today") }
  var selectedSlot by remember { mutableStateOf(BrandInfo.timeSlots.first()) }
  var paymentMethod by remember { mutableStateOf(PaymentMethod.PAY_AFTER_SERVICE) }
  var sectorExpanded by remember { mutableStateOf(false) }
  var errorMessage by remember { mutableStateOf<String?>(null) }

  val totalPayable = itemsToBook.sumOf { it.lineTotal }
  val totalSavings = itemsToBook.sumOf { it.lineSavings }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    Surface(
      color = Color.White,
      shape = RoundedCornerShape(18.dp),
      modifier = Modifier.fillMaxWidth(0.95f).heightIn(max = 680.dp),
    ) {
      Column {
        Row(
          modifier = Modifier.fillMaxWidth().background(RoyalBlue).padding(horizontal = 16.dp, vertical = 12.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Column {
            Text("Book Home Service (Noida)", style = MaterialTheme.typography.titleLarge, color = Color.White)
            Text(
              "Strict Noida, UP Service Area Verification",
              style = MaterialTheme.typography.bodySmall,
              color = Color.White.copy(alpha = 0.88f),
            )
          }
          IconButton(onClick = onDismiss) {
            Icon(Icons.Filled.Close, contentDescription = "Close checkout", tint = Color.White)
          }
        }

        Column(
          modifier = Modifier.weight(1f, fill = false).verticalScroll(rememberScrollState()).padding(14.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          // Strict Noida Badge
          Surface(color = SoftBlueTint, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
              Icon(Icons.Filled.LocationOn, contentDescription = null, tint = RoyalBlue, modifier = Modifier.size(18.dp))
              Spacer(Modifier.width(6.dp))
              Text(
                text = "Service Available Only in Noida, Uttar Pradesh",
                style = MaterialTheme.typography.labelMedium,
                color = RoyalBlue,
              )
            }
          }

          // Order summary pill
          Surface(
            color = CoolGrayBg,
            shape = RoundedCornerShape(10.dp),
            border = BorderStroke(1.dp, DividerSlate),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(modifier = Modifier.padding(10.dp)) {
              Text("Selected Services (${itemsToBook.sumOf { it.quantity }})", style = MaterialTheme.typography.titleSmall, color = SlateInk)
              Spacer(Modifier.height(4.dp))
              itemsToBook.forEach { ci ->
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                  Text(
                    text = "${ci.service.title} x${ci.quantity}",
                    style = MaterialTheme.typography.bodySmall,
                    color = SlateBody,
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                  )
                  Text(formatInr(ci.lineTotal), style = MaterialTheme.typography.labelMedium, color = RoyalBlue)
                }
              }
              Spacer(Modifier.height(4.dp))
              HorizontalDivider(color = DividerSlate)
              Spacer(Modifier.height(4.dp))
              Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Total Payable", style = MaterialTheme.typography.titleSmall, color = SlateInk)
                Text(
                  text = if (totalSavings > 0) "${formatInr(totalPayable)} (Save ${formatInr(totalSavings)})" else formatInr(totalPayable),
                  style = MaterialTheme.typography.titleSmall,
                  color = RoyalBlue,
                )
              }
            }
          }

          OutlinedTextField(
            value = fullName,
            onValueChange = { fullName = it; errorMessage = null },
            label = { Text("Full Name *") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().testTag("checkout_name_input"),
          )

          OutlinedTextField(
            value = phone,
            onValueChange = { if (it.length <= 10) phone = it.filter(Char::isDigit); errorMessage = null },
            label = { Text("Mobile Number (10 digits) *") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            singleLine = true,
            modifier = Modifier.fillMaxWidth().testTag("checkout_phone_input"),
          )

          // Noida Sector Selector
          ExposedDropdownMenuBox(
            expanded = sectorExpanded,
            onExpandedChange = { sectorExpanded = !sectorExpanded },
          ) {
            OutlinedTextField(
              value = selectedSector,
              onValueChange = {},
              readOnly = true,
              label = { Text("Noida Sector / Area (Noida Only) *") },
              trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = sectorExpanded) },
              modifier = Modifier.fillMaxWidth().menuAnchor().testTag("checkout_sector_dropdown"),
            )
            ExposedDropdownMenu(
              expanded = sectorExpanded,
              onDismissRequest = { sectorExpanded = false },
            ) {
              BrandInfo.noidaSectors.forEach { s ->
                DropdownMenuItem(
                  text = { Text(s) },
                  onClick = {
                    selectedSector = s
                    sectorExpanded = false
                    errorMessage = null
                  },
                )
              }
            }
          }

          OutlinedTextField(
            value = address,
            onValueChange = { address = it; errorMessage = null },
            label = { Text("Full Noida Address (Flat/House No., Tower, Landmark) *") },
            minLines = 2,
            maxLines = 3,
            modifier = Modifier.fillMaxWidth().testTag("checkout_address_input"),
          )

          Text("Preferred Date", style = MaterialTheme.typography.titleSmall, color = SlateInk)
          FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            upcomingDates.forEach { d ->
              val selected = d == selectedDate
              Surface(
                color = if (selected) RoyalBlue else CoolGrayBg,
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, if (selected) RoyalBlue else DividerSlate),
                modifier = Modifier.clip(RoundedCornerShape(8.dp)).clickable { selectedDate = d },
              ) {
                Text(
                  text = d,
                  style = MaterialTheme.typography.labelSmall,
                  color = if (selected) Color.White else SlateBody,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                )
              }
            }
          }

          Text("Preferred Time Slot", style = MaterialTheme.typography.titleSmall, color = SlateInk)
          FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            BrandInfo.timeSlots.forEach { slot ->
              val selected = slot == selectedSlot
              Surface(
                color = if (selected) RoyalBlue else CoolGrayBg,
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, if (selected) RoyalBlue else DividerSlate),
                modifier = Modifier.clip(RoundedCornerShape(8.dp)).clickable { selectedSlot = slot },
              ) {
                Text(
                  text = slot,
                  style = MaterialTheme.typography.labelSmall,
                  color = if (selected) Color.White else SlateBody,
                  modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp),
                )
              }
            }
          }

          Text("Payment Method", style = MaterialTheme.typography.titleSmall, color = SlateInk)
          Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            PaymentMethod.entries.forEach { method ->
              val selected = method == paymentMethod
              Surface(
                color = if (selected) SoftBlueTint else CoolGrayBg,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, if (selected) RoyalBlue else DividerSlate),
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable { paymentMethod = method },
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  RadioButton(selected = selected, onClick = { paymentMethod = method })
                  Spacer(Modifier.width(4.dp))
                  Column {
                    Text(method.title, style = MaterialTheme.typography.titleSmall, color = SlateInk)
                    Text(method.subtitle, style = MaterialTheme.typography.bodySmall, color = MutedSlate)
                  }
                }
              }
            }
          }

          if (errorMessage != null) {
            Surface(color = SoftRedTint, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
              Text(
                text = errorMessage!!,
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                color = DiscountRed,
                modifier = Modifier.padding(10.dp),
              )
            }
          }
        }

        HorizontalDivider(color = DividerSlate)
        Box(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
          Button(
            onClick = {
              if (fullName.trim().length < 2) {
                errorMessage = "Please enter your full name."
                return@Button
              }
              if (phone.trim().length != 10) {
                errorMessage = "Please enter a valid 10-digit mobile number."
                return@Button
              }
              val noidaErr = validateNoidaAddress(selectedSector, address)
              if (noidaErr != null) {
                errorMessage = noidaErr
                return@Button
              }
              onConfirmBooking(
                fullName,
                phone,
                selectedSector,
                address,
                selectedDate,
                selectedSlot,
                paymentMethod,
              )
            },
            colors = ButtonDefaults.buttonColors(containerColor = VibrantBlue, contentColor = Color.White),
            shape = RoundedCornerShape(10.dp),
            contentPadding = PaddingValues(vertical = 13.dp),
            modifier = Modifier.fillMaxWidth().testTag("confirm_booking_button"),
          ) {
            Text(
              text = "Confirm Booking • ${formatInr(totalPayable)}",
              style = MaterialTheme.typography.labelLarge,
            )
          }
        }
      }
    }
  }
}

@Composable
fun BookingReceiptDialog(
  record: BookingRecord,
  whatsAppUri: String,
  onDismiss: () -> Unit,
) {
  val context = LocalContext.current
  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    Surface(
      color = Color.White,
      shape = RoundedCornerShape(18.dp),
      modifier = Modifier.fillMaxWidth(0.93f).heightIn(max = 640.dp),
    ) {
      Column {
        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          modifier = Modifier.fillMaxWidth().background(SoftGreenTint).padding(16.dp),
        ) {
          Box(
            modifier = Modifier.size(48.dp).clip(CircleShape).background(WhatsAppGreen),
            contentAlignment = Alignment.Center,
          ) {
            Icon(Icons.Filled.CheckCircle, contentDescription = "Confirmed", tint = Color.White, modifier = Modifier.size(28.dp))
          }
          Spacer(Modifier.height(8.dp))
          Text("Booking Confirmed!", style = MaterialTheme.typography.headlineSmall, color = SlateInk)
          Text(
            text = "Booking ID: ${record.bookingId}",
            style = MaterialTheme.typography.labelLarge,
            color = WhatsAppGreen,
          )
        }

        Column(
          modifier = Modifier.weight(1f, fill = false).verticalScroll(rememberScrollState()).padding(14.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          ReceiptField("Customer", "${record.customerName} (${record.phone})")
          ReceiptField("Noida Address", "${record.fullAddress}, ${record.noidaSector}")
          ReceiptField("Schedule", "${record.preferredDate} • ${record.timeSlot}")
          ReceiptField("Payment", record.paymentMethod.title)

          HorizontalDivider(color = DividerSlate)
          Text("Booked Services", style = MaterialTheme.typography.titleSmall, color = SlateInk)
          record.items.forEach { ci ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
              Text(
                "${ci.service.title} x${ci.quantity}",
                style = MaterialTheme.typography.bodySmall,
                color = SlateBody,
                modifier = Modifier.weight(1f).padding(end = 8.dp),
              )
              Text(formatInr(ci.lineTotal), style = MaterialTheme.typography.labelMedium, color = RoyalBlue)
            }
          }
          HorizontalDivider(color = DividerSlate)
          Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Total Payable", style = MaterialTheme.typography.titleMedium, color = SlateInk)
            Text(formatInr(record.totalPayable), style = MaterialTheme.typography.titleLarge, color = RoyalBlue)
          }
          if (record.totalSavings > 0) {
            Text(
              "Total Savings: ${formatInr(record.totalSavings)}",
              style = MaterialTheme.typography.labelMedium,
              color = WhatsAppGreen,
            )
          }
        }

        Column(
          modifier = Modifier.fillMaxWidth().padding(14.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Button(
            onClick = { openExternalUrl(context, whatsAppUri) },
            colors = ButtonDefaults.buttonColors(containerColor = WhatsAppGreen, contentColor = Color.White),
            shape = RoundedCornerShape(10.dp),
            contentPadding = PaddingValues(vertical = 12.dp),
            modifier = Modifier.fillMaxWidth().testTag("receipt_whatsapp_button"),
          ) {
            Icon(Icons.Filled.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text("Send Booking Details on WhatsApp", style = MaterialTheme.typography.labelLarge)
          }

          Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
              onClick = { openPhoneDialer(context) },
              border = BorderStroke(1.dp, RoyalBlue),
              shape = RoundedCornerShape(10.dp),
              modifier = Modifier.weight(1f),
            ) {
              Icon(Icons.Filled.Call, contentDescription = null, tint = RoyalBlue, modifier = Modifier.size(16.dp))
              Spacer(Modifier.width(4.dp))
              Text("Call Owner", color = RoyalBlue)
            }
            Button(
              onClick = onDismiss,
              colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue),
              shape = RoundedCornerShape(10.dp),
              modifier = Modifier.weight(1f),
            ) {
              Text("Done")
            }
          }
        }
      }
    }
  }
}

@Composable
private fun ReceiptField(label: String, value: String) {
  Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
    Text(label, style = MaterialTheme.typography.bodySmall, color = MutedSlate, modifier = Modifier.width(96.dp))
    Text(value, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold), color = SlateInk, modifier = Modifier.weight(1f))
  }
}
