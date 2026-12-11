package com.example.ui.modals

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bathtub
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Kitchen
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Weekend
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
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.BrandInfo
import com.example.model.BookingRecord
import com.example.model.CartItem
import com.example.model.CustomerProfile
import com.example.model.ServiceCategory
import com.example.model.ServiceItem
import com.example.ui.components.CartPanelContent
import com.example.ui.components.ServicePhoto
import com.example.ui.components.formatInr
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

@Composable
fun ServiceDetailsDialog(
  service: ServiceItem,
  quantityInCart: Int,
  onDismiss: () -> Unit,
  onAddToCart: () -> Unit,
  onBookNow: () -> Unit,
) {
  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    Surface(
      color = Color.White,
      shape = RoundedCornerShape(18.dp),
      modifier = Modifier.fillMaxWidth(0.93f).heightIn(max = 620.dp),
    ) {
      Column {
        // Header
        Row(
          modifier = Modifier.fillMaxWidth().background(SoftBlueTint).padding(horizontal = 14.dp, vertical = 10.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Text(
            text = "Service Details",
            style = MaterialTheme.typography.titleMedium,
            color = RoyalBlue,
          )
          IconButton(onClick = onDismiss, modifier = Modifier.size(32.dp)) {
            Icon(Icons.Filled.Close, contentDescription = "Close details", tint = SlateInk)
          }
        }

        Column(
          modifier = Modifier.weight(1f, fill = false).verticalScroll(rememberScrollState()).padding(14.dp),
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            ServicePhoto(
              imageUrl = service.imageUrl,
              fallbackKey = service.fallbackKey,
              contentDescription = service.title,
              modifier = Modifier.size(84.dp).clip(RoundedCornerShape(10.dp)),
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(service.title, style = MaterialTheme.typography.titleMedium, color = SlateInk)
              Spacer(Modifier.height(4.dp))
              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(formatInr(service.price), style = MaterialTheme.typography.titleLarge, color = RoyalBlue)
                if (service.mrp > service.price) {
                  Spacer(Modifier.width(6.dp))
                  Text(
                    formatInr(service.mrp),
                    style = MaterialTheme.typography.bodySmall.copy(textDecoration = TextDecoration.LineThrough),
                    color = MutedSlate,
                  )
                }
              }
              Spacer(Modifier.height(4.dp))
              Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (service.savings > 0) {
                  Surface(color = SoftRedTint, shape = RoundedCornerShape(5.dp)) {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                    ) {
                      Icon(Icons.Filled.LocalOffer, contentDescription = null, tint = DiscountRed, modifier = Modifier.size(11.dp))
                      Spacer(Modifier.width(3.dp))
                      Text(service.savingsBadge, style = MaterialTheme.typography.labelSmall, color = DiscountRed)
                    }
                  }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                  Icon(Icons.Filled.Schedule, contentDescription = null, tint = MutedSlate, modifier = Modifier.size(12.dp))
                  Spacer(Modifier.width(3.dp))
                  Text(service.duration, style = MaterialTheme.typography.labelSmall, color = MutedSlate)
                }
              }
            }
          }

          Spacer(Modifier.height(14.dp))
          HorizontalDivider(color = DividerSlate)
          Spacer(Modifier.height(12.dp))

          Text("Service Checklist", style = MaterialTheme.typography.titleSmall, color = SlateInk)
          Spacer(Modifier.height(6.dp))
          service.bullets.forEach { b ->
            Row(modifier = Modifier.padding(vertical = 2.dp), verticalAlignment = Alignment.Top) {
              Text("•", color = RoyalBlue, fontWeight = FontWeight.Bold, modifier = Modifier.padding(end = 6.dp))
              Text(b, style = MaterialTheme.typography.bodySmall, color = SlateBody)
            }
          }

          if (service.inclusions.isNotEmpty()) {
            Spacer(Modifier.height(12.dp))
            Text("What's Included", style = MaterialTheme.typography.titleSmall, color = WhatsAppGreen)
            Spacer(Modifier.height(6.dp))
            service.inclusions.forEach { inc ->
              Row(modifier = Modifier.padding(vertical = 2.dp), verticalAlignment = Alignment.Top) {
                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = WhatsAppGreen, modifier = Modifier.size(14.dp).padding(top = 1.dp))
                Spacer(Modifier.width(6.dp))
                Text(inc, style = MaterialTheme.typography.bodySmall, color = SlateBody)
              }
            }
          }

          if (service.exclusions.isNotEmpty()) {
            Spacer(Modifier.height(12.dp))
            Text("Exclusions", style = MaterialTheme.typography.titleSmall, color = DiscountRed)
            Spacer(Modifier.height(6.dp))
            service.exclusions.forEach { exc ->
              Row(modifier = Modifier.padding(vertical = 2.dp), verticalAlignment = Alignment.Top) {
                Icon(Icons.Filled.Cancel, contentDescription = null, tint = DiscountRed, modifier = Modifier.size(14.dp).padding(top = 1.dp))
                Spacer(Modifier.width(6.dp))
                Text(exc, style = MaterialTheme.typography.bodySmall, color = SlateBody)
              }
            }
          }
        }

        HorizontalDivider(color = DividerSlate)
        Row(
          modifier = Modifier.fillMaxWidth().padding(12.dp),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          OutlinedButton(
            onClick = onAddToCart,
            border = BorderStroke(1.dp, RoyalBlue),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.weight(1f),
          ) {
            Text(
              text = if (quantityInCart > 0) "In Cart ($quantityInCart) +" else "Add to Cart",
              color = RoyalBlue,
              style = MaterialTheme.typography.labelLarge,
            )
          }
          Button(
            onClick = onBookNow,
            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = Color.White),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.weight(1f),
          ) {
            Text("Book Now", style = MaterialTheme.typography.labelLarge)
          }
        }
      }
    }
  }
}

@Composable
fun CleaningHubDialog(
  onDismiss: () -> Unit,
  onSelectCategory: (ServiceCategory) -> Unit,
) {
  Dialog(onDismissRequest = onDismiss) {
    Surface(
      color = Color.White,
      shape = RoundedCornerShape(16.dp),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column(modifier = Modifier.padding(16.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text("Choose Cleaning Service", style = MaterialTheme.typography.titleLarge, color = SlateInk)
          IconButton(onClick = onDismiss, modifier = Modifier.size(30.dp)) {
            Icon(Icons.Filled.Close, contentDescription = "Close")
          }
        }
        Text(
          text = "Select a Noida deep cleaning category",
          style = MaterialTheme.typography.bodySmall,
          color = MutedSlate,
        )
        Spacer(Modifier.height(12.dp))

        CleaningHubOptionCard(
          icon = Icons.Filled.Kitchen,
          title = "Kitchen Cleaning",
          subtitle = "11 Specialized Divisions + 40% OFF Full Combo",
          onClick = { onSelectCategory(ServiceCategory.KITCHEN_CLEANING) },
        )
        Spacer(Modifier.height(8.dp))
        CleaningHubOptionCard(
          icon = Icons.Filled.Bathtub,
          title = "Bathroom & Balcony Cleaning",
          subtitle = "Single, 2/3 Bathrooms, Move-in & Balconies",
          onClick = { onSelectCategory(ServiceCategory.BATHROOM_BALCONY) },
        )
        Spacer(Modifier.height(8.dp))
        CleaningHubOptionCard(
          icon = Icons.Filled.Weekend,
          title = "Sofa, Carpet & Mattress Cleaning",
          subtitle = "3–7 Seater Sofa, Upholstered Bed, Carpets & Cushions",
          onClick = { onSelectCategory(ServiceCategory.SOFA_CARPET_MATTRESS) },
        )
      }
    }
  }
}

@Composable
private fun CleaningHubOptionCard(
  icon: ImageVector,
  title: String,
  subtitle: String,
  onClick: () -> Unit,
) {
  Surface(
    color = CoolGrayBg,
    shape = RoundedCornerShape(12.dp),
    border = BorderStroke(1.dp, DividerSlate),
    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable(onClick = onClick),
  ) {
    Row(
      modifier = Modifier.padding(12.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Box(
        modifier = Modifier.size(40.dp).clip(RoundedCornerShape(10.dp)).background(SoftBlueTint),
        contentAlignment = Alignment.Center,
      ) {
        Icon(icon, contentDescription = null, tint = RoyalBlue, modifier = Modifier.size(22.dp))
      }
      Spacer(Modifier.width(12.dp))
      Column(modifier = Modifier.weight(1f)) {
        Text(title, style = MaterialTheme.typography.titleSmall, color = SlateInk)
        Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MutedSlate)
      }
      Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = RoyalBlue, modifier = Modifier.size(18.dp))
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartModalSheet(
  cartItems: List<CartItem>,
  totalMrp: Int,
  totalPayable: Int,
  totalSavings: Int,
  onIncrement: (String) -> Unit,
  onDecrement: (String) -> Unit,
  onProceedToBook: () -> Unit,
  onDismiss: () -> Unit,
) {
  ModalBottomSheet(
    onDismissRequest = onDismiss,
    containerColor = CoolGrayBg,
  ) {
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 6.dp)) {
      CartPanelContent(
        cartItems = cartItems,
        totalMrp = totalMrp,
        totalPayable = totalPayable,
        totalSavings = totalSavings,
        onIncrement = onIncrement,
        onDecrement = onDecrement,
        onProceedToBook = onProceedToBook,
      )
      Spacer(Modifier.height(20.dp))
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginSignupDialog(
  currentProfile: CustomerProfile?,
  bookings: List<BookingRecord>,
  onSaveProfile: (CustomerProfile) -> Unit,
  onLogout: () -> Unit,
  onOpenReceipt: (BookingRecord) -> Unit,
  onDismiss: () -> Unit,
) {
  var name by remember(currentProfile) { mutableStateOf(currentProfile?.fullName ?: "") }
  var phone by remember(currentProfile) { mutableStateOf(currentProfile?.phone ?: "") }
  var sector by remember(currentProfile) {
    mutableStateOf(currentProfile?.noidaSector ?: BrandInfo.noidaSectors.first())
  }
  var address by remember(currentProfile) { mutableStateOf(currentProfile?.addressLine ?: "") }
  var errorMsg by remember { mutableStateOf<String?>(null) }
  var sectorExpanded by remember { mutableStateOf(false) }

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
        Row(
          modifier = Modifier.fillMaxWidth().background(RoyalBlue).padding(horizontal = 16.dp, vertical = 12.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Column {
            Text(
              text = if (currentProfile == null) "Login / Sign Up" else "My Noida Account",
              style = MaterialTheme.typography.titleLarge,
              color = Color.White,
            )
            Text(
              text = "Fast checkout & Noida booking history",
              style = MaterialTheme.typography.bodySmall,
              color = Color.White.copy(alpha = 0.85f),
            )
          }
          IconButton(onClick = onDismiss) {
            Icon(Icons.Filled.Close, contentDescription = "Close", tint = Color.White)
          }
        }

        Column(
          modifier = Modifier.weight(1f, fill = false).verticalScroll(rememberScrollState()).padding(14.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          OutlinedTextField(
            value = name,
            onValueChange = { name = it; errorMsg = null },
            label = { Text("Full Name") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().testTag("login_name_input"),
          )
          OutlinedTextField(
            value = phone,
            onValueChange = { if (it.length <= 10) phone = it.filter(Char::isDigit); errorMsg = null },
            label = { Text("10-Digit Mobile Number") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            singleLine = true,
            modifier = Modifier.fillMaxWidth().testTag("login_phone_input"),
          )

          ExposedDropdownMenuBox(
            expanded = sectorExpanded,
            onExpandedChange = { sectorExpanded = !sectorExpanded },
          ) {
            OutlinedTextField(
              value = sector,
              onValueChange = {},
              readOnly = true,
              label = { Text("Noida Sector / Area (Noida, UP Only)") },
              trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = sectorExpanded) },
              modifier = Modifier.fillMaxWidth().menuAnchor(),
            )
            ExposedDropdownMenu(
              expanded = sectorExpanded,
              onDismissRequest = { sectorExpanded = false },
            ) {
              BrandInfo.noidaSectors.forEach { s ->
                DropdownMenuItem(
                  text = { Text(s) },
                  onClick = {
                    sector = s
                    sectorExpanded = false
                  },
                )
              }
            }
          }

          OutlinedTextField(
            value = address,
            onValueChange = { address = it },
            label = { Text("Flat / House No. & Society (Optional)") },
            modifier = Modifier.fillMaxWidth(),
          )

          if (errorMsg != null) {
            Text(errorMsg!!, style = MaterialTheme.typography.bodySmall, color = DiscountRed)
          }

          Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            if (currentProfile != null) {
              OutlinedButton(
                onClick = onLogout,
                border = BorderStroke(1.dp, DiscountRed),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.weight(1f),
              ) {
                Text("Sign Out", color = DiscountRed)
              }
            }
            Button(
              onClick = {
                val cleanName = name.trim()
                val cleanPhone = phone.trim()
                if (cleanName.length < 2) {
                  errorMsg = "Please enter your full name."
                  return@Button
                }
                if (cleanPhone.length != 10) {
                  errorMsg = "Please enter a valid 10-digit mobile number."
                  return@Button
                }
                onSaveProfile(CustomerProfile(cleanName, cleanPhone, sector, address.trim()))
              },
              colors = ButtonDefaults.buttonColors(containerColor = VibrantBlue),
              shape = RoundedCornerShape(10.dp),
              contentPadding = PaddingValues(vertical = 12.dp),
              modifier = Modifier.weight(1.4f).testTag("login_save_button"),
            ) {
              Text(if (currentProfile == null) "Save & Continue" else "Update Profile")
            }
          }

          if (bookings.isNotEmpty()) {
            Spacer(Modifier.height(6.dp))
            HorizontalDivider(color = DividerSlate)
            Spacer(Modifier.height(4.dp))
            Text("Recent Bookings (${bookings.size})", style = MaterialTheme.typography.titleMedium, color = SlateInk)
            bookings.take(5).forEach { b ->
              Surface(
                color = CoolGrayBg,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, DividerSlate),
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable { onOpenReceipt(b) },
              ) {
                Row(
                  modifier = Modifier.padding(10.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Filled.ReceiptLong, contentDescription = null, tint = RoyalBlue, modifier = Modifier.size(20.dp))
                    Spacer(Modifier.width(8.dp))
                    Column {
                      Text(b.bookingId, style = MaterialTheme.typography.titleSmall, color = SlateInk)
                      Text("${b.preferredDate} • ${b.items.size} service(s)", style = MaterialTheme.typography.bodySmall, color = MutedSlate)
                    }
                  }
                  Text(formatInr(b.totalPayable), style = MaterialTheme.typography.labelLarge, color = RoyalBlue)
                }
              }
            }
          }
        }
      }
    }
  }
}
