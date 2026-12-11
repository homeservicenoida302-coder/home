package com.example.ui.modals

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.RestartAlt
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.ServiceCategory
import com.example.model.ServiceItem
import com.example.ui.components.formatInr
import com.example.ui.theme.CoolGrayBg
import com.example.ui.theme.DiscountRed
import com.example.ui.theme.DividerSlate
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SlateBody
import com.example.ui.theme.SlateInk
import com.example.ui.theme.SoftBlueTint
import com.example.ui.theme.VibrantBlue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminManagerModal(
  isUnlocked: Boolean,
  services: List<ServiceItem>,
  onVerifyPin: (String) -> Boolean,
  onLockAdmin: () -> Unit,
  onUpdateService: (ServiceItem) -> Unit,
  onAddNewService: (
    categoryId: String,
    title: String,
    price: Int,
    mrp: Int,
    duration: String,
    bullets: List<String>,
    imageUrl: String,
  ) -> Unit,
  onDeleteService: (String) -> Unit,
  onResetDefaults: () -> Unit,
  onDismiss: () -> Unit,
) {
  var pinInput by remember { mutableStateOf("") }
  var pinError by remember { mutableStateOf(false) }

  var selectedCategory by remember { mutableStateOf(ServiceCategory.KITCHEN_CLEANING) }
  var editingService by remember { mutableStateOf<ServiceItem?>(null) }
  var showAddForm by remember { mutableStateOf(false) }
  var showResetConfirm by remember { mutableStateOf(false) }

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
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Column {
            Text("Manage Services & Prices", style = MaterialTheme.typography.titleLarge, color = Color.White)
            Text("Owner Admin Panel (Saved Locally)", style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.85f))
          }
          IconButton(onClick = onDismiss) {
            Icon(Icons.Filled.Close, contentDescription = "Close admin", tint = Color.White)
          }
        }

        if (!isUnlocked) {
          Column(
            modifier = Modifier.fillMaxWidth().padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Icon(Icons.Filled.Lock, contentDescription = null, tint = RoyalBlue, modifier = Modifier.size(36.dp))
            Text("Enter Admin PIN", style = MaterialTheme.typography.titleLarge, color = SlateInk)
            Text("Default Owner PIN: 1234", style = MaterialTheme.typography.bodySmall, color = MutedSlate)
            OutlinedTextField(
              value = pinInput,
              onValueChange = { if (it.length <= 6) pinInput = it; pinError = false },
              label = { Text("PIN") },
              visualTransformation = PasswordVisualTransformation(),
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
              singleLine = true,
              modifier = Modifier.fillMaxWidth().testTag("admin_pin_input"),
            )
            if (pinError) {
              Text("Incorrect PIN. Default PIN is 1234.", style = MaterialTheme.typography.bodySmall, color = DiscountRed)
            }
            Button(
              onClick = {
                if (!onVerifyPin(pinInput)) {
                  pinError = true
                }
              },
              colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue),
              shape = RoundedCornerShape(10.dp),
              modifier = Modifier.fillMaxWidth().testTag("admin_unlock_button"),
            ) {
              Text("Unlock Price Manager")
            }
          }
        } else if (editingService != null) {
          EditServiceForm(
            service = editingService!!,
            onSave = { updated ->
              onUpdateService(updated)
              editingService = null
            },
            onCancel = { editingService = null },
          )
        } else if (showAddForm) {
          AddServiceForm(
            initialCategory = selectedCategory,
            onSave = { catId, title, price, mrp, dur, bullets, img ->
              onAddNewService(catId, title, price, mrp, dur, bullets, img)
              showAddForm = false
            },
            onCancel = { showAddForm = false },
          )
        } else {
          Column(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Button(
                onClick = { showAddForm = true },
                colors = ButtonDefaults.buttonColors(containerColor = VibrantBlue),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                modifier = Modifier.weight(1f).testTag("admin_add_service_button"),
              ) {
                Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text("Add Service", style = MaterialTheme.typography.labelMedium)
              }
              OutlinedButton(
                onClick = { showResetConfirm = true },
                border = BorderStroke(1.dp, DiscountRed),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                modifier = Modifier.weight(1f),
              ) {
                Icon(Icons.Filled.RestartAlt, contentDescription = null, tint = DiscountRed, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text("Reset Rates", color = DiscountRed, style = MaterialTheme.typography.labelMedium)
              }
              OutlinedButton(
                onClick = onLockAdmin,
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
              ) {
                Text("Lock", style = MaterialTheme.typography.labelMedium)
              }
            }

            if (showResetConfirm) {
              Spacer(Modifier.height(8.dp))
              Surface(color = CoolGrayBg, shape = RoundedCornerShape(10.dp), border = BorderStroke(1.dp, DiscountRed)) {
                Row(
                  modifier = Modifier.fillMaxWidth().padding(10.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Text("Restore default rate chart?", style = MaterialTheme.typography.bodySmall, color = SlateInk)
                  Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    OutlinedButton(onClick = { showResetConfirm = false }, contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)) {
                      Text("No", style = MaterialTheme.typography.labelSmall)
                    }
                    Button(
                      onClick = {
                        onResetDefaults()
                        showResetConfirm = false
                      },
                      colors = ButtonDefaults.buttonColors(containerColor = DiscountRed),
                      contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    ) {
                      Text("Yes, Reset", style = MaterialTheme.typography.labelSmall)
                    }
                  }
                }
              }
            }

            Spacer(Modifier.height(10.dp))

            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
              items(ServiceCategory.entries) { cat ->
                val selected = cat == selectedCategory
                Surface(
                  color = if (selected) RoyalBlue else CoolGrayBg,
                  shape = RoundedCornerShape(16.dp),
                  border = BorderStroke(1.dp, if (selected) RoyalBlue else DividerSlate),
                  modifier = Modifier.clip(RoundedCornerShape(16.dp)).clickable { selectedCategory = cat },
                ) {
                  Text(
                    cat.shortName,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (selected) Color.White else SlateBody,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                  )
                }
              }
            }

            Spacer(Modifier.height(10.dp))
            HorizontalDivider(color = DividerSlate)

            val filtered = services.filter { it.categoryId == selectedCategory.id }
            LazyColumn(
              modifier = Modifier.fillMaxWidth().heightIn(max = 380.dp),
              verticalArrangement = Arrangement.spacedBy(8.dp),
              contentPadding = PaddingValues(vertical = 10.dp),
            ) {
              items(filtered, key = { it.id }) { svc ->
                Surface(
                  color = CoolGrayBg,
                  shape = RoundedCornerShape(10.dp),
                  border = BorderStroke(1.dp, DividerSlate),
                  modifier = Modifier.fillMaxWidth(),
                ) {
                  Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                  ) {
                    Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                      Text(svc.title, style = MaterialTheme.typography.titleSmall, color = SlateInk)
                      Text(
                        "Price: ${formatInr(svc.price)}  |  MRP: ${formatInr(svc.mrp)}  |  ${svc.savingsBadge}",
                        style = MaterialTheme.typography.bodySmall,
                        color = RoyalBlue,
                      )
                    }
                    Row {
                      IconButton(onClick = { editingService = svc }) {
                        Icon(Icons.Filled.Edit, contentDescription = "Edit ${svc.title}", tint = RoyalBlue, modifier = Modifier.size(19.dp))
                      }
                      IconButton(onClick = { onDeleteService(svc.id) }) {
                        Icon(Icons.Filled.Delete, contentDescription = "Delete ${svc.title}", tint = DiscountRed, modifier = Modifier.size(19.dp))
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun EditServiceForm(
  service: ServiceItem,
  onSave: (ServiceItem) -> Unit,
  onCancel: () -> Unit,
) {
  var title by remember { mutableStateOf(service.title) }
  var priceText by remember { mutableStateOf(service.price.toString()) }
  var mrpText by remember { mutableStateOf(service.mrp.toString()) }
  var duration by remember { mutableStateOf(service.duration) }
  var imageUrl by remember { mutableStateOf(service.imageUrl) }

  Column(
    modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(14.dp),
    verticalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    Text("Edit Service Rate & Title", style = MaterialTheme.typography.titleMedium, color = RoyalBlue)
    OutlinedTextField(
      value = title,
      onValueChange = { title = it },
      label = { Text("Service Title") },
      modifier = Modifier.fillMaxWidth(),
    )
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = priceText,
        onValueChange = { priceText = it.filter(Char::isDigit) },
        label = { Text("Offer Price (₹)") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.weight(1f),
      )
      OutlinedTextField(
        value = mrpText,
        onValueChange = { mrpText = it.filter(Char::isDigit) },
        label = { Text("Original MRP (₹)") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.weight(1f),
      )
    }
    OutlinedTextField(
      value = duration,
      onValueChange = { duration = it },
      label = { Text("Duration (e.g. 45 mins)") },
      modifier = Modifier.fillMaxWidth(),
    )
    OutlinedTextField(
      value = imageUrl,
      onValueChange = { imageUrl = it },
      label = { Text("Image URL (Optional)") },
      modifier = Modifier.fillMaxWidth(),
    )
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
      OutlinedButton(onClick = onCancel, modifier = Modifier.weight(1f)) { Text("Cancel") }
      Button(
        onClick = {
          val p = priceText.toIntOrNull() ?: service.price
          val m = (mrpText.toIntOrNull() ?: service.mrp).coerceAtLeast(p)
          onSave(
            service.copy(
              title = title.trim().ifBlank { service.title },
              price = p,
              mrp = m,
              duration = duration.trim().ifBlank { service.duration },
              imageUrl = imageUrl.trim(),
            )
          )
        },
        colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue),
        modifier = Modifier.weight(1f),
      ) {
        Text("Save Changes")
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddServiceForm(
  initialCategory: ServiceCategory,
  onSave: (
    categoryId: String,
    title: String,
    price: Int,
    mrp: Int,
    duration: String,
    bullets: List<String>,
    imageUrl: String,
  ) -> Unit,
  onCancel: () -> Unit,
) {
  var category by remember { mutableStateOf(initialCategory) }
  var expanded by remember { mutableStateOf(false) }
  var title by remember { mutableStateOf("") }
  var priceText by remember { mutableStateOf("450") }
  var mrpText by remember { mutableStateOf("650") }
  var duration by remember { mutableStateOf("45 mins") }
  var bulletsRaw by remember { mutableStateOf("Trained Noida specialist\nEco-safe solutions & tools") }
  var imageUrl by remember { mutableStateOf("") }
  var error by remember { mutableStateOf<String?>(null) }

  Column(
    modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(14.dp),
    verticalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    Text("Add New Service", style = MaterialTheme.typography.titleMedium, color = RoyalBlue)

    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
      OutlinedTextField(
        value = category.displayName,
        onValueChange = {},
        readOnly = true,
        label = { Text("Category") },
        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
        modifier = Modifier.fillMaxWidth().menuAnchor(),
      )
      ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
        ServiceCategory.entries.forEach { cat ->
          DropdownMenuItem(
            text = { Text(cat.displayName) },
            onClick = { category = cat; expanded = false },
          )
        }
      }
    }

    OutlinedTextField(
      value = title,
      onValueChange = { title = it; error = null },
      label = { Text("Service Title *") },
      modifier = Modifier.fillMaxWidth(),
    )
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      OutlinedTextField(
        value = priceText,
        onValueChange = { priceText = it.filter(Char::isDigit) },
        label = { Text("Price (₹) *") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.weight(1f),
      )
      OutlinedTextField(
        value = mrpText,
        onValueChange = { mrpText = it.filter(Char::isDigit) },
        label = { Text("MRP (₹)") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.weight(1f),
      )
    }
    OutlinedTextField(
      value = duration,
      onValueChange = { duration = it },
      label = { Text("Duration") },
      modifier = Modifier.fillMaxWidth(),
    )
    OutlinedTextField(
      value = bulletsRaw,
      onValueChange = { bulletsRaw = it },
      label = { Text("Bullet Points (one per line)") },
      minLines = 2,
      modifier = Modifier.fillMaxWidth(),
    )
    OutlinedTextField(
      value = imageUrl,
      onValueChange = { imageUrl = it },
      label = { Text("Image URL (Optional)") },
      modifier = Modifier.fillMaxWidth(),
    )
    if (error != null) {
      Text(error!!, style = MaterialTheme.typography.bodySmall, color = DiscountRed)
    }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
      OutlinedButton(onClick = onCancel, modifier = Modifier.weight(1f)) { Text("Cancel") }
      Button(
        onClick = {
          if (title.trim().length < 3) {
            error = "Please enter a service title."
            return@Button
          }
          val p = priceText.toIntOrNull() ?: 450
          val m = (mrpText.toIntOrNull() ?: p).coerceAtLeast(p)
          val bullets = bulletsRaw.lines().map { it.trim() }.filter { it.isNotEmpty() }
          onSave(category.id, title, p, m, duration, bullets, imageUrl)
        },
        colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue),
        modifier = Modifier.weight(1f),
      ) {
        Text("Add Service")
      }
    }
  }
}
