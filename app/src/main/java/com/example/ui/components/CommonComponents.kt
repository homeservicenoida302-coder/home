package com.example.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.HomeRepairService
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.R
import com.example.data.BrandInfo
import com.example.model.CartItem
import com.example.model.CustomerProfile
import com.example.ui.theme.DiscountRed
import com.example.ui.theme.DividerSlate
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SlateInk
import com.example.ui.theme.SoftBlueTint
import com.example.ui.theme.SoftGreenTint
import com.example.ui.theme.SoftSurfaceGray
import com.example.ui.theme.VibrantBlue
import com.example.ui.theme.WarmAmber
import com.example.ui.theme.WhatsAppGreen
import java.text.NumberFormat
import java.util.Locale

fun formatInr(amount: Int): String {
  val fmt = NumberFormat.getNumberInstance(Locale("en", "IN"))
  return "₹${fmt.format(amount)}"
}

@DrawableRes
fun fallbackDrawableForKey(key: String): Int =
  when (key) {
    "kitchen" -> R.drawable.img_service_kitchen
    "bathroom" -> R.drawable.img_service_bathroom
    "upholstery" -> R.drawable.img_promo_upholstery
    "hero" -> R.drawable.img_hero_technician
    else -> R.drawable.img_service_ac_repair
  }

@Composable
fun ServicePhoto(
  imageUrl: String,
  fallbackKey: String,
  contentDescription: String,
  modifier: Modifier = Modifier,
) {
  val fallbackRes = fallbackDrawableForKey(fallbackKey)
  if (imageUrl.isNotBlank()) {
    AsyncImage(
      model =
        ImageRequest.Builder(LocalContext.current)
          .data(imageUrl)
          .crossfade(true)
          .build(),
      contentDescription = contentDescription,
      placeholder = painterResource(id = fallbackRes),
      error = painterResource(id = fallbackRes),
      contentScale = ContentScale.Crop,
      modifier = modifier,
    )
  } else {
    Image(
      painter = painterResource(id = fallbackRes),
      contentDescription = contentDescription,
      contentScale = ContentScale.Crop,
      modifier = modifier,
    )
  }
}

fun openExternalUrl(context: Context, url: String) {
  runCatching {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    context.startActivity(intent)
  }
}

fun openPhoneDialer(context: Context, telUri: String = BrandInfo.PHONE_URI) {
  runCatching {
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse(telUri))
    context.startActivity(intent)
  }
}

@Composable
fun TopStickyHeader(
  cartCount: Int,
  customerProfile: CustomerProfile?,
  onLogoClick: () -> Unit,
  onCartClick: () -> Unit,
  onLoginClick: () -> Unit,
  onAdminClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val context = LocalContext.current
  Surface(
    color = Color.White,
    shadowElevation = 3.dp,
    modifier = modifier.fillMaxWidth(),
  ) {
    Column(modifier = Modifier.statusBarsPadding()) {
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        // Left: Compact HOME SERVICE badge/logo
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier =
            Modifier
              .clip(RoundedCornerShape(8.dp))
              .clickable(onClick = onLogoClick)
              .minimumInteractiveComponentSize()
              .padding(end = 4.dp)
              .testTag("header_logo"),
        ) {
          Box(
            modifier =
              Modifier
                .size(30.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(RoyalBlue),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Filled.HomeRepairService,
              contentDescription = "Home Service logo",
              tint = WarmAmber,
              modifier = Modifier.size(18.dp),
            )
          }
          Spacer(Modifier.width(6.dp))
          Column {
            Text(
              text = "HOME SERVICE",
              style = MaterialTheme.typography.titleSmall.copy(fontSize = 12.5.sp, fontWeight = FontWeight.ExtraBold),
              color = RoyalBlue,
              maxLines = 1,
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = Icons.Filled.LocationOn,
                contentDescription = "Noida location",
                tint = DiscountRed,
                modifier = Modifier.size(10.dp),
              )
              Spacer(Modifier.width(2.dp))
              Text(
                text = "Noida, UP Only",
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp),
                color = MutedSlate,
                maxLines = 1,
              )
            }
          }
        }

        // Right: Compact actions (Helpline, Cart, Login, Admin)
        Row(verticalAlignment = Alignment.CenterVertically) {
          // Call Helpline Pill
          Surface(
            color = SoftBlueTint,
            shape = RoundedCornerShape(20.dp),
            modifier =
              Modifier
                .minimumInteractiveComponentSize()
                .clip(RoundedCornerShape(20.dp))
                .clickable { openPhoneDialer(context) }
                .testTag("header_call_button"),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Filled.Call,
                contentDescription = "Call helpline 9569841887",
                tint = RoyalBlue,
                modifier = Modifier.size(14.dp),
              )
              Spacer(Modifier.width(3.dp))
              Text(
                text = "9569841887",
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold),
                color = RoyalBlue,
                maxLines = 1,
              )
            }
          }

          // Cart icon with badge
          IconButton(
            onClick = onCartClick,
            modifier = Modifier.testTag("header_cart_button"),
          ) {
            BadgedBox(
              badge = {
                if (cartCount > 0) {
                  Badge(containerColor = DiscountRed, contentColor = Color.White) {
                    Text(cartCount.toString(), fontSize = 9.5.sp)
                  }
                }
              }
            ) {
              Icon(
                imageVector = Icons.Filled.ShoppingCart,
                contentDescription = "Open cart",
                tint = SlateInk,
                modifier = Modifier.size(20.dp),
              )
            }
          }

          // Login / Account Button
          Surface(
            color = if (customerProfile != null) SoftGreenTint else RoyalBlue,
            shape = RoundedCornerShape(8.dp),
            modifier =
              Modifier
                .minimumInteractiveComponentSize()
                .clip(RoundedCornerShape(8.dp))
                .clickable(onClick = onLoginClick)
                .testTag("header_login_button"),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Filled.Person,
                contentDescription = "Login or Profile",
                tint = if (customerProfile != null) WhatsAppGreen else Color.White,
                modifier = Modifier.size(14.dp),
              )
              Spacer(Modifier.width(3.dp))
              Text(
                text = customerProfile?.fullName?.substringBefore(" ")?.take(8) ?: "Login",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = if (customerProfile != null) WhatsAppGreen else Color.White,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
          }

          // Admin Gear Button
          IconButton(
            onClick = onAdminClick,
            modifier = Modifier.testTag("header_admin_button"),
          ) {
            Icon(
              imageVector = Icons.Filled.Settings,
              contentDescription = "Manage Services & Prices",
              tint = MutedSlate,
              modifier = Modifier.size(19.dp),
            )
          }
        }
      }

      // Slim Noida-Only Strip
      Box(
        modifier =
          Modifier
            .fillMaxWidth()
            .background(SoftBlueTint)
            .padding(horizontal = 12.dp, vertical = 4.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Filled.CheckCircle,
              contentDescription = null,
              tint = RoyalBlue,
              modifier = Modifier.size(12.dp),
            )
            Spacer(Modifier.width(4.dp))
            Text(
              text = "Service Available Only in Noida, UP",
              style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
              color = RoyalBlue,
            )
          }
          Text(
            text = "Owner: ${BrandInfo.OWNER_NAME}",
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
            color = MutedSlate,
          )
        }
      }
    }
  }
}

@Composable
fun FloatingContactButtons(
  extraBottomPadding: Boolean,
  modifier: Modifier = Modifier,
) {
  val context = LocalContext.current
  Column(
    horizontalAlignment = Alignment.End,
    verticalArrangement = Arrangement.spacedBy(8.dp),
    modifier =
      modifier
        .navigationBarsPadding()
        .padding(end = 14.dp, bottom = if (extraBottomPadding) 78.dp else 14.dp),
  ) {
    SmallFloatingActionButton(
      onClick = { openPhoneDialer(context) },
      containerColor = RoyalBlue,
      contentColor = Color.White,
      shape = CircleShape,
      modifier = Modifier.size(48.dp).testTag("fab_call_button"),
    ) {
      Icon(
        imageVector = Icons.Filled.Call,
        contentDescription = "Direct Call Shailendra Rajput",
        modifier = Modifier.size(20.dp),
      )
    }
    SmallFloatingActionButton(
      onClick = {
        openExternalUrl(
          context,
          "${BrandInfo.WHATSAPP_BASE}?text=${Uri.encode("Hi Shailendra, I would like to book a Home Service in Noida.")}",
        )
      },
      containerColor = WhatsAppGreen,
      contentColor = Color.White,
      shape = CircleShape,
      modifier = Modifier.size(48.dp).testTag("fab_whatsapp_button"),
    ) {
      Icon(
        imageVector = Icons.Filled.Chat,
        contentDescription = "Chat on WhatsApp",
        modifier = Modifier.size(20.dp),
      )
    }
  }
}

@Composable
fun CartPanelContent(
  cartItems: List<CartItem>,
  totalMrp: Int,
  totalPayable: Int,
  totalSavings: Int,
  onIncrement: (String) -> Unit,
  onDecrement: (String) -> Unit,
  onProceedToBook: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    color = Color.White,
    shape = RoundedCornerShape(14.dp),
    border = BorderStroke(1.dp, DividerSlate),
    modifier = modifier.fillMaxWidth(),
  ) {
    Column(modifier = Modifier.padding(14.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = "Your Cart",
          style = MaterialTheme.typography.titleLarge,
          color = SlateInk,
        )
        Surface(color = SoftBlueTint, shape = RoundedCornerShape(6.dp)) {
          Text(
            text = "Noida, UP",
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = RoyalBlue,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
          )
        }
      }

      Spacer(Modifier.height(10.dp))
      HorizontalDivider(color = DividerSlate)
      Spacer(Modifier.height(10.dp))

      if (cartItems.isEmpty()) {
        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          modifier = Modifier.fillMaxWidth().padding(vertical = 20.dp),
        ) {
          Box(
            modifier =
              Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(SoftBlueTint),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Outlined.ShoppingBag,
              contentDescription = "Empty cart",
              tint = RoyalBlue,
              modifier = Modifier.size(32.dp),
            )
          }
          Spacer(Modifier.height(10.dp))
          Text(
            text = "Your Cart is Empty",
            style = MaterialTheme.typography.titleMedium,
            color = SlateInk,
          )
          Spacer(Modifier.height(4.dp))
          Text(
            text = "Add Kitchen, Bathroom, Sofa or Plumbing services to book in Noida.",
            style = MaterialTheme.typography.bodySmall,
            color = MutedSlate,
          )
        }
      } else {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          cartItems.forEach { item ->
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                Text(
                  text = item.service.title,
                  style = MaterialTheme.typography.titleSmall,
                  color = SlateInk,
                  maxLines = 2,
                  overflow = TextOverflow.Ellipsis,
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                  Text(
                    text = formatInr(item.lineTotal),
                    style = MaterialTheme.typography.labelLarge,
                    color = RoyalBlue,
                  )
                  Spacer(Modifier.width(6.dp))
                  if (item.lineMrp > item.lineTotal) {
                    Text(
                      text = formatInr(item.lineMrp),
                      style = MaterialTheme.typography.bodySmall.copy(textDecoration = TextDecoration.LineThrough),
                      color = MutedSlate,
                    )
                  }
                }
              }

              // Compact stepper
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier =
                  Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .border(1.dp, RoyalBlue, RoundedCornerShape(8.dp))
                    .background(SoftBlueTint),
              ) {
                Box(
                  modifier =
                    Modifier
                      .minimumInteractiveComponentSize()
                      .clickable { onDecrement(item.service.id) }
                      .padding(horizontal = 8.dp, vertical = 6.dp),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = Icons.Filled.Remove,
                    contentDescription = "Decrease quantity",
                    tint = RoyalBlue,
                    modifier = Modifier.size(15.dp),
                  )
                }
                Text(
                  text = item.quantity.toString(),
                  style = MaterialTheme.typography.labelLarge,
                  color = RoyalBlue,
                  modifier = Modifier.padding(horizontal = 4.dp),
                )
                Box(
                  modifier =
                    Modifier
                      .minimumInteractiveComponentSize()
                      .clickable { onIncrement(item.service.id) }
                      .padding(horizontal = 8.dp, vertical = 6.dp),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Increase quantity",
                    tint = RoyalBlue,
                    modifier = Modifier.size(15.dp),
                  )
                }
              }
            }
          }
        }

        Spacer(Modifier.height(12.dp))
        HorizontalDivider(color = DividerSlate)
        Spacer(Modifier.height(10.dp))

        if (totalSavings > 0) {
          Surface(
            color = SoftGreenTint,
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Text(
              text = "You save ${formatInr(totalSavings)} on this Noida booking!",
              style = MaterialTheme.typography.labelMedium,
              color = WhatsAppGreen,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            )
          }
          Spacer(Modifier.height(10.dp))
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Text("Original MRP", style = MaterialTheme.typography.bodySmall, color = MutedSlate)
          Text(
            formatInr(totalMrp),
            style = MaterialTheme.typography.bodySmall.copy(textDecoration = TextDecoration.LineThrough),
            color = MutedSlate,
          )
        }
        Spacer(Modifier.height(4.dp))
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text("Total Payable", style = MaterialTheme.typography.titleMedium, color = SlateInk)
          Text(
            formatInr(totalPayable),
            style = MaterialTheme.typography.headlineSmall,
            color = RoyalBlue,
          )
        }

        Spacer(Modifier.height(12.dp))
        Button(
          onClick = onProceedToBook,
          colors = ButtonDefaults.buttonColors(containerColor = VibrantBlue, contentColor = Color.White),
          shape = RoundedCornerShape(10.dp),
          contentPadding = PaddingValues(vertical = 12.dp),
          modifier = Modifier.fillMaxWidth().testTag("cart_proceed_to_book_button"),
        ) {
          Text("Proceed to Book", style = MaterialTheme.typography.labelLarge)
        }
      }
    }
  }
}
