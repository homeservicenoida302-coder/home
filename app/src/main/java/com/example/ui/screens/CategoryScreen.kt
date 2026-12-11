package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.CartItem
import com.example.model.ServiceCategory
import com.example.model.ServiceItem
import com.example.ui.components.CartPanelContent
import com.example.ui.components.ServicePhoto
import com.example.ui.components.formatInr
import com.example.ui.theme.CoolGrayBg
import com.example.ui.theme.DeepAmber
import com.example.ui.theme.DiscountRed
import com.example.ui.theme.DividerSlate
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SlateBody
import com.example.ui.theme.SlateInk
import com.example.ui.theme.SoftAmberTint
import com.example.ui.theme.SoftBlueTint
import com.example.ui.theme.SoftRedTint
import com.example.ui.theme.VibrantBlue
import com.example.ui.theme.WarmAmber

@Composable
fun CategoryScreen(
  category: ServiceCategory,
  categoryServices: List<ServiceItem>,
  cartItems: List<CartItem>,
  cartQuantities: Map<String, Int>,
  totalMrp: Int,
  totalPayable: Int,
  totalSavings: Int,
  onSelectCategory: (ServiceCategory) -> Unit,
  onBackHome: () -> Unit,
  onViewDetails: (ServiceItem) -> Unit,
  onAddToCart: (String) -> Unit,
  onIncrementCart: (String) -> Unit,
  onDecrementCart: (String) -> Unit,
  onDirectBook: (ServiceItem) -> Unit,
  onProceedToBook: () -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onBackHome)

  BoxWithConstraints(modifier = modifier.fillMaxSize().background(CoolGrayBg)) {
    val isExpanded = maxWidth >= 840.dp

    Column(modifier = Modifier.fillMaxSize()) {
      // Top Back Link + Category switcher chips
      Surface(color = Color.White, shadowElevation = 1.dp) {
        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 6.dp)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier =
              Modifier
                .clip(RoundedCornerShape(8.dp))
                .clickable(onClick = onBackHome)
                .minimumInteractiveComponentSize()
                .padding(horizontal = 4.dp, vertical = 4.dp)
                .testTag("back_to_home_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = "Back to Home Page",
              tint = RoyalBlue,
              modifier = Modifier.size(18.dp),
            )
            Spacer(Modifier.width(6.dp))
            Text(
              text = "Back to Home Page",
              style = MaterialTheme.typography.labelLarge,
              color = RoyalBlue,
            )
          }

          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            contentPadding = PaddingValues(top = 4.dp, bottom = 2.dp),
          ) {
            items(ServiceCategory.entries) { cat ->
              val selected = cat == category
              Surface(
                color = if (selected) RoyalBlue else CoolGrayBg,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, if (selected) RoyalBlue else DividerSlate),
                modifier =
                  Modifier
                    .clip(RoundedCornerShape(18.dp))
                    .clickable { onSelectCategory(cat) },
              ) {
                Text(
                  text = cat.shortName,
                  style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                  color = if (selected) Color.White else SlateBody,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                )
              }
            }
          }
        }
      }

      // Blue-to-Yellow Gradient Category Header Banner
      Box(
        modifier =
          Modifier
            .fillMaxWidth()
            .background(
              Brush.horizontalGradient(
                colors = listOf(RoyalBlue, VibrantBlue, DeepAmber, WarmAmber)
              )
            )
            .padding(horizontal = 16.dp, vertical = 14.dp),
      ) {
        Column {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
              text = category.displayName,
              style = MaterialTheme.typography.headlineSmall,
              color = Color.White,
            )
            if (category.promoTag != null) {
              Spacer(Modifier.width(8.dp))
              Surface(color = Color.White, shape = RoundedCornerShape(6.dp)) {
                Text(
                  text = category.promoTag,
                  style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                  color = RoyalBlue,
                  modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                )
              }
            }
          }
          Spacer(Modifier.height(3.dp))
          Text(
            text = "${categoryServices.size} Services • ${category.subtitle}",
            style = MaterialTheme.typography.bodySmall,
            color = Color.White.copy(alpha = 0.94f),
          )
        }
      }

      // Split Layout (Desktop/Tablet: Left List + Right Sticky Cart | Phone: Stacked List)
      if (isExpanded) {
        Row(
          modifier = Modifier.fillMaxSize().padding(14.dp),
          horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          LazyColumn(
            modifier = Modifier.weight(1.55f),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 80.dp),
          ) {
            items(categoryServices, key = { it.id }) { svc ->
              ServiceListCard(
                service = svc,
                quantity = cartQuantities[svc.id] ?: 0,
                onViewDetails = { onViewDetails(svc) },
                onAdd = { onAddToCart(svc.id) },
                onIncrement = { onIncrementCart(svc.id) },
                onDecrement = { onDecrementCart(svc.id) },
                onDirectBook = { onDirectBook(svc) },
              )
            }
          }

          Box(modifier = Modifier.weight(1f)) {
            CartPanelContent(
              cartItems = cartItems,
              totalMrp = totalMrp,
              totalPayable = totalPayable,
              totalSavings = totalSavings,
              onIncrement = onIncrementCart,
              onDecrement = onDecrementCart,
              onProceedToBook = onProceedToBook,
            )
          }
        }
      } else {
        LazyColumn(
          modifier = Modifier.fillMaxSize(),
          verticalArrangement = Arrangement.spacedBy(10.dp),
          contentPadding =
            PaddingValues(
              start = 12.dp,
              end = 12.dp,
              top = 12.dp,
              bottom = if (cartItems.isNotEmpty()) 110.dp else 80.dp,
            ),
        ) {
          items(categoryServices, key = { it.id }) { svc ->
            ServiceListCard(
              service = svc,
              quantity = cartQuantities[svc.id] ?: 0,
              onViewDetails = { onViewDetails(svc) },
              onAdd = { onAddToCart(svc.id) },
              onIncrement = { onIncrementCart(svc.id) },
              onDecrement = { onDecrementCart(svc.id) },
              onDirectBook = { onDirectBook(svc) },
            )
          }
        }
      }
    }
  }
}

@Composable
fun ServiceListCard(
  service: ServiceItem,
  quantity: Int,
  onViewDetails: () -> Unit,
  onAdd: () -> Unit,
  onIncrement: () -> Unit,
  onDecrement: () -> Unit,
  onDirectBook: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    color = Color.White,
    shape = RoundedCornerShape(14.dp),
    border = BorderStroke(1.dp, DividerSlate),
    shadowElevation = 1.dp,
    modifier = modifier.fillMaxWidth().testTag("service_card_${service.id}"),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(12.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.Top,
    ) {
      // LEFT SIDE: Title, Price + Strikethrough MRP, Red tag ₹XXX OFF, View Details, 4-5 bullets
      Column(
        modifier = Modifier.weight(1f).padding(end = 10.dp),
      ) {
        if (service.badgeLabel != null) {
          Surface(
            color = SoftAmberTint,
            shape = RoundedCornerShape(5.dp),
            modifier = Modifier.padding(bottom = 4.dp),
          ) {
            Text(
              text = service.badgeLabel,
              style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp, fontWeight = FontWeight.ExtraBold),
              color = DeepAmber,
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
            )
          }
        }

        Text(
          text = service.title,
          style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
          color = SlateInk,
        )

        Spacer(Modifier.height(4.dp))

        // Price Row
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(
            text = formatInr(service.price),
            style = MaterialTheme.typography.titleLarge.copy(fontSize = 16.sp),
            color = RoyalBlue,
          )
          if (service.mrp > service.price) {
            Spacer(Modifier.width(6.dp))
            Text(
              text = formatInr(service.mrp),
              style =
                MaterialTheme.typography.bodySmall.copy(
                  textDecoration = TextDecoration.LineThrough,
                  fontSize = 12.sp,
                ),
              color = MutedSlate,
            )
          }
          Spacer(Modifier.width(8.dp))
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Filled.Schedule,
              contentDescription = null,
              tint = MutedSlate,
              modifier = Modifier.size(12.dp),
            )
            Spacer(Modifier.width(2.dp))
            Text(
              text = service.duration,
              style = MaterialTheme.typography.labelSmall,
              color = MutedSlate,
            )
          }
        }

        if (service.savings > 0) {
          Spacer(Modifier.height(4.dp))
          Surface(color = SoftRedTint, shape = RoundedCornerShape(5.dp)) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.LocalOffer,
                contentDescription = null,
                tint = DiscountRed,
                modifier = Modifier.size(11.dp),
              )
              Spacer(Modifier.width(3.dp))
              Text(
                text = service.savingsBadge,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, fontSize = 10.sp),
                color = DiscountRed,
              )
            }
          }
        }

        Spacer(Modifier.height(6.dp))
        Text(
          text = "View Details →",
          style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
          color = VibrantBlue,
          modifier =
            Modifier
              .clip(RoundedCornerShape(4.dp))
              .clickable(onClick = onViewDetails)
              .padding(vertical = 2.dp)
              .testTag("view_details_${service.id}"),
        )

        Spacer(Modifier.height(6.dp))
        HorizontalDivider(color = DividerSlate.copy(alpha = 0.7f))
        Spacer(Modifier.height(6.dp))

        // Bullet points
        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
          service.bullets.take(5).forEach { bullet ->
            Row(verticalAlignment = Alignment.Top) {
              Text(
                text = "•",
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                color = RoyalBlue,
                modifier = Modifier.padding(end = 5.dp),
              )
              Text(
                text = bullet,
                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp, lineHeight = 14.5.sp),
                color = SlateBody,
              )
            }
          }
        }
      }

      // RIGHT SIDE: Compact Photo (106dp) + Add/Stepper underneath + Book Now quick action
      Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(108.dp),
      ) {
        ServicePhoto(
          imageUrl = service.imageUrl,
          fallbackKey = service.fallbackKey,
          contentDescription = service.title,
          modifier = Modifier.size(106.dp).clip(RoundedCornerShape(10.dp)),
        )

        Spacer(Modifier.height(6.dp))

        if (quantity <= 0) {
          Surface(
            color = Color.White,
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.5.dp, RoyalBlue),
            modifier =
              Modifier
                .fillMaxWidth()
                .height(36.dp)
                .clip(RoundedCornerShape(8.dp))
                .clickable(onClick = onAdd)
                .testTag("add_service_${service.id}"),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Text(
                text = "Add",
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = RoyalBlue,
              )
            }
          }
        } else {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier =
              Modifier
                .fillMaxWidth()
                .height(36.dp)
                .clip(RoundedCornerShape(8.dp))
                .border(1.5.dp, RoyalBlue, RoundedCornerShape(8.dp))
                .background(SoftBlueTint),
          ) {
            Box(
              modifier =
                Modifier
                  .weight(1f)
                  .height(36.dp)
                  .clickable(onClick = onDecrement)
                  .testTag("dec_service_${service.id}"),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.Remove,
                contentDescription = "Remove one",
                tint = RoyalBlue,
                modifier = Modifier.size(16.dp),
              )
            }
            Text(
              text = quantity.toString(),
              style = MaterialTheme.typography.labelLarge,
              color = RoyalBlue,
            )
            Box(
              modifier =
                Modifier
                  .weight(1f)
                  .height(36.dp)
                  .clickable(onClick = onIncrement)
                  .testTag("inc_service_${service.id}"),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = "Add one more",
                tint = RoyalBlue,
                modifier = Modifier.size(16.dp),
              )
            }
          }
        }

        Spacer(Modifier.height(5.dp))

        Button(
          onClick = onDirectBook,
          colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = Color.White),
          shape = RoundedCornerShape(8.dp),
          contentPadding = PaddingValues(horizontal = 6.dp, vertical = 4.dp),
          modifier = Modifier.fillMaxWidth().height(34.dp).testTag("book_now_${service.id}"),
        ) {
          Text(
            text = "Book Now",
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
          )
        }
      }
    }
  }
}

@Composable
fun FloatingBottomCartBar(
  cartCount: Int,
  totalPayable: Int,
  totalSavings: Int,
  onViewCart: () -> Unit,
  onProceedToBook: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    color = RoyalBlue,
    shadowElevation = 10.dp,
    shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
    modifier = modifier.fillMaxWidth(),
  ) {
    Row(
      modifier =
        Modifier
          .fillMaxWidth()
          .navigationBarsPadding()
          .padding(horizontal = 14.dp, vertical = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.clickable(onClick = onViewCart).weight(1f),
      ) {
        Icon(
          imageVector = Icons.Filled.ShoppingCart,
          contentDescription = "Cart summary",
          tint = WarmAmber,
          modifier = Modifier.size(22.dp),
        )
        Spacer(Modifier.width(10.dp))
        Column {
          Text(
            text = "$cartCount Item${if (cartCount > 1) "s" else ""} • ${formatInr(totalPayable)}",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = Color.White,
          )
          if (totalSavings > 0) {
            Text(
              text = "Saving ${formatInr(totalSavings)} • View Cart",
              style = MaterialTheme.typography.labelSmall,
              color = WarmAmber,
            )
          }
        }
      }

      Button(
        onClick = onProceedToBook,
        colors = ButtonDefaults.buttonColors(containerColor = WarmAmber, contentColor = SlateInk),
        shape = RoundedCornerShape(10.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        modifier = Modifier.testTag("floating_cart_book_button"),
      ) {
        Text(
          text = "Proceed to Book",
          style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
        )
      }
    }
  }
}
