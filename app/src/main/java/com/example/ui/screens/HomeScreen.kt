package com.example.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CleaningServices
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ElectricalServices
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.FormatPaint
import androidx.compose.material.icons.filled.Handyman
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Plumbing
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Wallet
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.BrandInfo
import com.example.model.ServiceCategory
import com.example.model.ServiceItem
import com.example.ui.components.ServicePhoto
import com.example.ui.components.formatInr
import com.example.ui.components.openExternalUrl
import com.example.ui.components.openPhoneDialer
import com.example.ui.theme.CoolGrayBg
import com.example.ui.theme.DeepAmber
import com.example.ui.theme.DeepNavyBlue
import com.example.ui.theme.DiscountRed
import com.example.ui.theme.DividerSlate
import com.example.ui.theme.MutedSlate
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SlateBody
import com.example.ui.theme.SlateInk
import com.example.ui.theme.SoftAmberTint
import com.example.ui.theme.SoftBlueTint
import com.example.ui.theme.SoftSurfaceGray
import com.example.ui.theme.VibrantBlue
import com.example.ui.theme.WarmAmber
import com.example.ui.theme.WhatsAppGreen

@Composable
fun HomeScreen(
  services: List<ServiceItem>,
  searchQuery: String,
  searchResults: List<ServiceItem>,
  cartQuantities: Map<String, Int>,
  onSearchQueryChange: (String) -> Unit,
  onSelectCategory: (ServiceCategory) -> Unit,
  onOpenCleaningHub: () -> Unit,
  onOpenServiceDetail: (ServiceItem) -> Unit,
  onAddToCart: (String) -> Unit,
  onIncrementCart: (String) -> Unit,
  onDecrementCart: (String) -> Unit,
  onDirectBook: (ServiceItem) -> Unit,
  onOpenAdmin: () -> Unit,
  hasBottomCartBar: Boolean,
  modifier: Modifier = Modifier,
) {
  BoxWithConstraints(modifier = modifier.fillMaxSize().background(CoolGrayBg)) {
    val maxContentWidth = if (maxWidth > 900.dp) 860.dp else maxWidth

    LazyColumn(
      contentPadding = PaddingValues(bottom = if (hasBottomCartBar) 104.dp else 80.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      modifier = Modifier.fillMaxSize(),
    ) {
      // 1. Compact Blue-Tinted Hero Banner + Floating Search Bar
      item {
        Column(
          modifier = Modifier.widthIn(max = maxContentWidth).fillMaxWidth(),
        ) {
          Box(modifier = Modifier.fillMaxWidth()) {
            // Compact Hero Banner
            Box(
              modifier =
                Modifier
                  .fillMaxWidth()
                  .height(176.dp)
                  .background(RoyalBlue),
            ) {
              Image(
                painter = painterResource(id = R.drawable.img_hero_technician),
                contentDescription = "Expert Home Service technician in Noida",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
              )
              Box(
                modifier =
                  Modifier
                    .fillMaxSize()
                    .background(
                      Brush.horizontalGradient(
                        colors =
                          listOf(
                            DeepNavyBlue.copy(alpha = 0.92f),
                            RoyalBlue.copy(alpha = 0.72f),
                            RoyalBlue.copy(alpha = 0.18f),
                          )
                      )
                    )
              )
              Column(
                modifier =
                  Modifier
                    .fillMaxSize()
                    .padding(start = 16.dp, end = 120.dp, top = 18.dp, bottom = 30.dp),
                verticalArrangement = Arrangement.Center,
              ) {
                Surface(
                  color = WarmAmber,
                  shape = RoundedCornerShape(6.dp),
                ) {
                  Text(
                    text = "NOIDA EXCLUSIVE",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold, fontSize = 9.5.sp),
                    color = SlateInk,
                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                  )
                }
                Spacer(Modifier.height(6.dp))
                Text(
                  text = "Expert Home Services, On Your Demands",
                  style = MaterialTheme.typography.headlineSmall.copy(fontSize = 17.5.sp, lineHeight = 22.sp),
                  color = Color.White,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                  text = "Your Home, Our Priority — Exclusively in Noida",
                  style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.5.sp),
                  color = Color.White.copy(alpha = 0.92f),
                )
              }
            }

            // Floating Rounded White Search Bar overlapping bottom of hero
            Surface(
              color = Color.White,
              shadowElevation = 5.dp,
              shape = RoundedCornerShape(24.dp),
              border = BorderStroke(1.dp, DividerSlate),
              modifier =
                Modifier
                  .align(Alignment.BottomCenter)
                  .offset(y = 22.dp)
                  .padding(horizontal = 14.dp)
                  .fillMaxWidth()
                  .height(46.dp),
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxSize().padding(horizontal = 14.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.Search,
                  contentDescription = "Search services",
                  tint = RoyalBlue,
                  modifier = Modifier.size(19.dp),
                )
                Spacer(Modifier.width(8.dp))
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                  if (searchQuery.isEmpty()) {
                    Text(
                      text = "Search AC Repair, Kitchen Cleaning, Sofa Cleaning...",
                      style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                      color = MutedSlate,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis,
                    )
                  }
                  BasicTextField(
                    value = searchQuery,
                    onValueChange = onSearchQueryChange,
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodyMedium.copy(color = SlateInk),
                    modifier = Modifier.fillMaxWidth().testTag("home_search_input"),
                  )
                }
                if (searchQuery.isNotEmpty()) {
                  IconButton(
                    onClick = { onSearchQueryChange("") },
                    modifier = Modifier.size(32.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Close,
                      contentDescription = "Clear search",
                      tint = MutedSlate,
                      modifier = Modifier.size(16.dp),
                    )
                  }
                }
              }
            }
          }
          Spacer(Modifier.height(30.dp))
        }
      }

      // Live Search Results (if typing)
      if (searchQuery.isNotBlank()) {
        item {
          Column(
            modifier =
              Modifier
                .widthIn(max = maxContentWidth)
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 4.dp),
          ) {
            Text(
              text = "Search Results (${searchResults.size})",
              style = MaterialTheme.typography.titleMedium,
              color = SlateInk,
            )
            Spacer(Modifier.height(8.dp))
            if (searchResults.isEmpty()) {
              Surface(
                color = Color.White,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, DividerSlate),
                modifier = Modifier.fillMaxWidth(),
              ) {
                Text(
                  text = "No matching services found for \"$searchQuery\". Try AC, Kitchen, Sofa, or Tap.",
                  style = MaterialTheme.typography.bodySmall,
                  color = MutedSlate,
                  modifier = Modifier.padding(14.dp),
                )
              }
            } else {
              Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                searchResults.take(8).forEach { svc ->
                  ServiceListCard(
                    service = svc,
                    quantity = cartQuantities[svc.id] ?: 0,
                    onViewDetails = { onOpenServiceDetail(svc) },
                    onAdd = { onAddToCart(svc.id) },
                    onIncrement = { onIncrementCart(svc.id) },
                    onDecrement = { onDecrementCart(svc.id) },
                    onDirectBook = { onDirectBook(svc) },
                  )
                }
              }
            }
            Spacer(Modifier.height(14.dp))
          }
        }
      }

      // 2. Exclusive Offers Banner Card
      item {
        Column(
          modifier =
            Modifier
              .widthIn(max = maxContentWidth)
              .fillMaxWidth()
              .padding(horizontal = 14.dp),
        ) {
          Text(
            text = "Exclusive Offers",
            style = MaterialTheme.typography.titleMedium,
            color = SlateInk,
          )
          Spacer(Modifier.height(8.dp))
          Surface(
            shape = RoundedCornerShape(14.dp),
            shadowElevation = 2.dp,
            modifier =
              Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .clickable { onSelectCategory(ServiceCategory.SOFA_CARPET_MATTRESS) }
                .testTag("promo_upholstered_bed_banner"),
          ) {
            Box(
              modifier =
                Modifier
                  .fillMaxWidth()
                  .height(124.dp)
                  .background(
                    Brush.horizontalGradient(
                      colors = listOf(RoyalBlue, VibrantBlue, Color(0xFF2B74EA))
                    )
                  ),
            ) {
              Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Column(
                  modifier = Modifier.weight(1.25f).padding(start = 14.dp, top = 10.dp, bottom = 10.dp, end = 8.dp),
                  verticalArrangement = Arrangement.Center,
                ) {
                  Text(
                    text = "UPHOLSTERED BED",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold, fontSize = 14.sp),
                    color = Color.White,
                  )
                  Text(
                    text = "Cleaning — UP TO 45% OFF",
                    style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp),
                    color = WarmAmber,
                  )
                  Spacer(Modifier.height(2.dp))
                  Text(
                    text = "Deep vacuum & allergen sanitization",
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.5.sp),
                    color = Color.White.copy(alpha = 0.88f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                  )
                  Spacer(Modifier.height(8.dp))
                  Surface(
                    color = WarmAmber,
                    shape = RoundedCornerShape(20.dp),
                    modifier =
                      Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .clickable {
                          val featured = services.firstOrNull { it.id == "sc_upholstered_bed" }
                          if (featured != null) onDirectBook(featured)
                          else onSelectCategory(ServiceCategory.SOFA_CARPET_MATTRESS)
                        }
                        .testTag("promo_book_now_button"),
                  ) {
                    Text(
                      text = "BOOK NOW",
                      style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                      color = SlateInk,
                      modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp),
                    )
                  }
                }
                Image(
                  painter = painterResource(id = R.drawable.img_promo_upholstery),
                  contentDescription = "Upholstered bed cleaning technician",
                  contentScale = ContentScale.Crop,
                  modifier =
                    Modifier
                      .weight(1f)
                      .fillMaxSize()
                      .padding(6.dp)
                      .clip(RoundedCornerShape(10.dp)),
                )
              }
            }
          }
          Spacer(Modifier.height(14.dp))
        }
      }

      // 3. Explore Our Services (Compact 3x2 Icon Grid)
      item {
        Column(
          modifier =
            Modifier
              .widthIn(max = maxContentWidth)
              .fillMaxWidth()
              .padding(horizontal = 14.dp),
        ) {
          Text(
            text = "Explore Our Services",
            style = MaterialTheme.typography.titleMedium,
            color = SlateInk,
          )
          Spacer(Modifier.height(8.dp))
          Surface(
            color = Color.White,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, DividerSlate),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(10.dp),
              verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                ExploreGridTile(
                  title = "AC & Appliances\nRepair",
                  icon = Icons.Filled.AcUnit,
                  tint = RoyalBlue,
                  onClick = { onSelectCategory(ServiceCategory.AC_APPLIANCES) },
                  testTag = "grid_ac_appliances",
                  modifier = Modifier.weight(1f),
                )
                ExploreGridTile(
                  title = "Cleaning",
                  icon = Icons.Filled.CleaningServices,
                  tint = VibrantBlue,
                  onClick = onOpenCleaningHub,
                  testTag = "grid_cleaning",
                  modifier = Modifier.weight(1f),
                )
                ExploreGridTile(
                  title = "Home\nPainting",
                  icon = Icons.Filled.FormatPaint,
                  tint = DeepAmber,
                  onClick = { onSelectCategory(ServiceCategory.HOME_PAINTING) },
                  testTag = "grid_painting",
                  modifier = Modifier.weight(1f),
                )
              }
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                ExploreGridTile(
                  title = "Electrician",
                  icon = Icons.Filled.ElectricalServices,
                  tint = DeepAmber,
                  onClick = { onSelectCategory(ServiceCategory.ELECTRICIAN) },
                  testTag = "grid_electrician",
                  modifier = Modifier.weight(1f),
                )
                ExploreGridTile(
                  title = "Plumber",
                  icon = Icons.Filled.Plumbing,
                  tint = RoyalBlue,
                  onClick = { onSelectCategory(ServiceCategory.PLUMBER) },
                  testTag = "grid_plumber",
                  modifier = Modifier.weight(1f),
                )
                ExploreGridTile(
                  title = "Carpenter",
                  icon = Icons.Filled.Handyman,
                  tint = VibrantBlue,
                  onClick = { onSelectCategory(ServiceCategory.CARPENTER) },
                  testTag = "grid_carpenter",
                  modifier = Modifier.weight(1f),
                )
              }
            }
          }
          Spacer(Modifier.height(14.dp))
        }
      }

      // 4. Appliance Repair (2-Column Compact Cards)
      item {
        Column(
          modifier =
            Modifier
              .widthIn(max = maxContentWidth)
              .fillMaxWidth()
              .padding(horizontal = 14.dp),
        ) {
          SectionHeaderRow(
            title = "Appliance Repair",
            onSeeAll = { onSelectCategory(ServiceCategory.AC_APPLIANCES) },
          )
          Spacer(Modifier.height(8.dp))
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            CompactPhotoCard(
              title = "AC Repair and Service",
              priceText = "From ₹449",
              badge = null,
              drawableRes = R.drawable.img_service_ac_repair,
              onClick = { onSelectCategory(ServiceCategory.AC_APPLIANCES) },
              testTag = "card_appliance_ac",
              modifier = Modifier.weight(1f),
            )
            CompactPhotoCard(
              title = "Washing Machine Repair",
              priceText = "From ₹349",
              badge = null,
              drawableRes = R.drawable.img_hero_technician,
              onClick = { onSelectCategory(ServiceCategory.AC_APPLIANCES) },
              testTag = "card_appliance_wm",
              modifier = Modifier.weight(1f),
            )
          }
          Spacer(Modifier.height(14.dp))
        }
      }

      // 5. Most Booked (2-Column Compact Promo Cards)
      item {
        Column(
          modifier =
            Modifier
              .widthIn(max = maxContentWidth)
              .fillMaxWidth()
              .padding(horizontal = 14.dp),
        ) {
          SectionHeaderRow(
            title = "Most Booked",
            onSeeAll = { onSelectCategory(ServiceCategory.SOFA_CARPET_MATTRESS) },
          )
          Spacer(Modifier.height(8.dp))
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            CompactPhotoCard(
              title = "AC Repair and Service",
              priceText = "₹449 onwards",
              badge = "UP TO 40% OFF",
              drawableRes = R.drawable.img_service_ac_repair,
              onClick = { onSelectCategory(ServiceCategory.AC_APPLIANCES) },
              testTag = "card_most_booked_ac",
              modifier = Modifier.weight(1f),
            )
            CompactPhotoCard(
              title = "Sofa Cleaning",
              priceText = "₹349 onwards",
              badge = "UP TO 45% OFF",
              drawableRes = R.drawable.img_promo_upholstery,
              onClick = { onSelectCategory(ServiceCategory.SOFA_CARPET_MATTRESS) },
              testTag = "card_most_booked_sofa",
              modifier = Modifier.weight(1f),
            )
          }
          Spacer(Modifier.height(14.dp))
        }
      }

      // 6. Home Cleaning (2-Column Compact Photo Cards)
      item {
        Column(
          modifier =
            Modifier
              .widthIn(max = maxContentWidth)
              .fillMaxWidth()
              .padding(horizontal = 14.dp),
        ) {
          SectionHeaderRow(
            title = "Home Cleaning",
            onSeeAll = onOpenCleaningHub,
          )
          Spacer(Modifier.height(8.dp))
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            CompactPhotoCard(
              title = "Bathroom Cleaning",
              priceText = "From ₹450",
              badge = "HARD-WATER CARE",
              drawableRes = R.drawable.img_service_bathroom,
              onClick = { onSelectCategory(ServiceCategory.BATHROOM_BALCONY) },
              testTag = "card_home_cleaning_bathroom",
              modifier = Modifier.weight(1f),
            )
            CompactPhotoCard(
              title = "Kitchen Cleaning",
              priceText = "11 Divisions • ₹450+",
              badge = "40% OFF COMBO",
              drawableRes = R.drawable.img_service_kitchen,
              onClick = { onSelectCategory(ServiceCategory.KITCHEN_CLEANING) },
              testTag = "card_home_cleaning_kitchen",
              modifier = Modifier.weight(1f),
            )
          }
          Spacer(Modifier.height(14.dp))
        }
      }

      // 7. Plumber Service (Centered Compact Card)
      item {
        Column(
          modifier =
            Modifier
              .widthIn(max = maxContentWidth)
              .fillMaxWidth()
              .padding(horizontal = 14.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
        ) {
          Text(
            text = "Plumber Service",
            style = MaterialTheme.typography.titleMedium,
            color = SlateInk,
            modifier = Modifier.fillMaxWidth(),
          )
          Spacer(Modifier.height(8.dp))
          Surface(
            color = Color.White,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, DividerSlate),
            modifier =
              Modifier
                .fillMaxWidth(0.68f)
                .clip(RoundedCornerShape(14.dp))
                .clickable { onSelectCategory(ServiceCategory.PLUMBER) }
                .testTag("card_plumber_service"),
          ) {
            Row(
              modifier = Modifier.padding(10.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              ServicePhoto(
                imageUrl = "",
                fallbackKey = "ac",
                contentDescription = "Plumber Service Noida",
                modifier = Modifier.size(64.dp).clip(RoundedCornerShape(10.dp)),
              )
              Spacer(Modifier.width(10.dp))
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = "Plumber Service",
                  style = MaterialTheme.typography.titleSmall,
                  color = SlateInk,
                )
                Text(
                  text = "Tap Repair ₹49 • Mixer ₹199",
                  style = MaterialTheme.typography.bodySmall,
                  color = RoyalBlue,
                  fontWeight = FontWeight.SemiBold,
                )
                Text(
                  text = "Tap to view all 6 rates →",
                  style = MaterialTheme.typography.labelSmall,
                  color = MutedSlate,
                )
              }
            }
          }
          Spacer(Modifier.height(16.dp))
        }
      }

      // 8. SEO & Trust Section ("Why Choose Home Service Noida?")
      item {
        Column(
          modifier =
            Modifier
              .widthIn(max = maxContentWidth)
              .fillMaxWidth()
              .padding(horizontal = 14.dp),
        ) {
          Surface(
            color = Color.White,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, DividerSlate),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(modifier = Modifier.padding(14.dp)) {
              Text(
                text = "Why Choose Home Service Noida?",
                style = MaterialTheme.typography.titleMedium,
                color = RoyalBlue,
              )
              Spacer(Modifier.height(10.dp))
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                TrustMiniTile(
                  icon = Icons.Filled.Verified,
                  title = "Noida Verified Pros",
                  desc = "Trained & background-checked staff",
                  modifier = Modifier.weight(1f),
                )
                TrustMiniTile(
                  icon = Icons.Filled.Wallet,
                  title = "₹50 Lower Rates",
                  desc = "Transparent pricing & zero hidden fees",
                  modifier = Modifier.weight(1f),
                )
              }
              Spacer(Modifier.height(8.dp))
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                TrustMiniTile(
                  icon = Icons.Filled.Shield,
                  title = "30-Day Warranty",
                  desc = "Assured service quality & re-visit",
                  modifier = Modifier.weight(1f),
                )
                TrustMiniTile(
                  icon = Icons.Filled.Star,
                  title = "Pay After Service",
                  desc = "Cash, UPI or Card on completion",
                  modifier = Modifier.weight(1f),
                )
              }
            }
          }
          Spacer(Modifier.height(16.dp))
        }
      }

      // 9. Professional Footer
      item {
        val context = LocalContext.current
        Surface(
          color = DeepNavyBlue,
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier =
              Modifier
                .widthIn(max = maxContentWidth)
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 18.dp),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = "HOME SERVICE • NOIDA",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                color = WarmAmber,
              )
              Surface(
                color = Color.White.copy(alpha = 0.14f),
                shape = RoundedCornerShape(6.dp),
                modifier =
                  Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .clickable(onClick = onOpenAdmin)
                    .minimumInteractiveComponentSize(),
              ) {
                Text(
                  text = "Manage Rates",
                  style = MaterialTheme.typography.labelSmall,
                  color = Color.White,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                )
              }
            }
            Spacer(Modifier.height(6.dp))
            Text(
              text = "Service Available Only in Noida, Uttar Pradesh",
              style = MaterialTheme.typography.labelMedium,
              color = Color.White,
            )
            Spacer(Modifier.height(10.dp))
            HorizontalDivider(color = Color.White.copy(alpha = 0.16f))
            Spacer(Modifier.height(10.dp))
            Text(
              text = "Owner: ${BrandInfo.OWNER_NAME}",
              style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
              color = Color.White,
            )
            Spacer(Modifier.height(4.dp))
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.clickable { openPhoneDialer(context) },
            ) {
              Icon(Icons.Filled.Call, contentDescription = null, tint = WarmAmber, modifier = Modifier.size(14.dp))
              Spacer(Modifier.width(6.dp))
              Text(
                text = "Helpline & WhatsApp: ${BrandInfo.PHONE_DISPLAY}",
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.9f),
              )
            }
            Spacer(Modifier.height(4.dp))
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.clickable { openExternalUrl(context, "mailto:${BrandInfo.EMAIL}") },
            ) {
              Icon(Icons.Filled.Email, contentDescription = null, tint = WarmAmber, modifier = Modifier.size(14.dp))
              Spacer(Modifier.width(6.dp))
              Text(
                text = BrandInfo.EMAIL,
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.9f),
              )
            }
            Spacer(Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.Top) {
              Icon(
                Icons.Filled.LocationOn,
                contentDescription = null,
                tint = WarmAmber,
                modifier = Modifier.size(14.dp).padding(top = 2.dp),
              )
              Spacer(Modifier.width(6.dp))
              Text(
                text = "Registered Address: ${BrandInfo.ADDRESS}",
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.8f),
              )
            }
            Spacer(Modifier.height(10.dp))
            Text(
              text = "© 2026 Home Service Noida • All Rights Reserved",
              style = MaterialTheme.typography.labelSmall,
              color = Color.White.copy(alpha = 0.6f),
            )
          }
        }
      }
    }
  }
}

@Composable
private fun ExploreGridTile(
  title: String,
  icon: ImageVector,
  tint: Color,
  onClick: () -> Unit,
  testTag: String,
  modifier: Modifier = Modifier,
) {
  Surface(
    color = CoolGrayBg,
    shape = RoundedCornerShape(10.dp),
    border = BorderStroke(1.dp, DividerSlate),
    modifier =
      modifier
        .height(82.dp)
        .clip(RoundedCornerShape(10.dp))
        .clickable(onClick = onClick)
        .testTag(testTag),
  ) {
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center,
      modifier = Modifier.padding(6.dp),
    ) {
      Box(
        modifier =
          Modifier
            .size(34.dp)
            .clip(CircleShape)
            .background(SoftBlueTint),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = icon,
          contentDescription = title,
          tint = tint,
          modifier = Modifier.size(19.dp),
        )
      }
      Spacer(Modifier.height(5.dp))
      Text(
        text = title,
        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.5.sp, lineHeight = 12.5.sp),
        color = SlateInk,
        textAlign = TextAlign.Center,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
      )
    }
  }
}

@Composable
private fun SectionHeaderRow(
  title: String,
  onSeeAll: () -> Unit,
) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Text(
      text = title,
      style = MaterialTheme.typography.titleMedium,
      color = SlateInk,
    )
    Row(
      verticalAlignment = Alignment.CenterVertically,
      modifier =
        Modifier
          .clip(RoundedCornerShape(6.dp))
          .clickable(onClick = onSeeAll)
          .padding(horizontal = 4.dp, vertical = 2.dp),
    ) {
      Text(
        text = "View All",
        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
        color = RoyalBlue,
      )
      Spacer(Modifier.width(2.dp))
      Icon(
        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
        contentDescription = "View all $title",
        tint = RoyalBlue,
        modifier = Modifier.size(13.dp),
      )
    }
  }
}

@Composable
private fun CompactPhotoCard(
  title: String,
  priceText: String,
  badge: String?,
  @DrawableRes drawableRes: Int,
  onClick: () -> Unit,
  testTag: String,
  modifier: Modifier = Modifier,
) {
  Surface(
    color = Color.White,
    shape = RoundedCornerShape(12.dp),
    border = BorderStroke(1.dp, DividerSlate),
    modifier =
      modifier
        .clip(RoundedCornerShape(12.dp))
        .clickable(onClick = onClick)
        .testTag(testTag),
  ) {
    Column {
      Box(
        modifier =
          Modifier
            .fillMaxWidth()
            .height(92.dp)
            .background(SoftSurfaceGray),
      ) {
        Image(
          painter = painterResource(id = drawableRes),
          contentDescription = title,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
        )
        if (badge != null) {
          Surface(
            color = DiscountRed,
            shape = RoundedCornerShape(bottomEnd = 8.dp),
            modifier = Modifier.align(Alignment.TopStart),
          ) {
            Text(
              text = badge,
              style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, fontWeight = FontWeight.Bold),
              color = Color.White,
              modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
            )
          }
        }
      }
      Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
        Text(
          text = title,
          style = MaterialTheme.typography.titleSmall,
          color = SlateInk,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
        Spacer(Modifier.height(2.dp))
        Text(
          text = priceText,
          style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
          color = RoyalBlue,
          maxLines = 1,
        )
      }
    }
  }
}

@Composable
private fun TrustMiniTile(
  icon: ImageVector,
  title: String,
  desc: String,
  modifier: Modifier = Modifier,
) {
  Surface(
    color = CoolGrayBg,
    shape = RoundedCornerShape(10.dp),
    modifier = modifier,
  ) {
    Row(
      modifier = Modifier.padding(9.dp),
      verticalAlignment = Alignment.Top,
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = RoyalBlue,
        modifier = Modifier.size(18.dp),
      )
      Spacer(Modifier.width(7.dp))
      Column {
        Text(title, style = MaterialTheme.typography.labelMedium, color = SlateInk)
        Text(
          desc,
          style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
          color = MutedSlate,
          lineHeight = 13.sp,
        )
      }
    }
  }
}
