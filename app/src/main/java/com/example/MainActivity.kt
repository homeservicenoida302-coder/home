package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.CartItem
import com.example.ui.components.FloatingContactButtons
import com.example.ui.components.TopStickyHeader
import com.example.ui.modals.AdminManagerModal
import com.example.ui.modals.BookingReceiptDialog
import com.example.ui.modals.CartModalSheet
import com.example.ui.modals.CheckoutBookingDialog
import com.example.ui.modals.CleaningHubDialog
import com.example.ui.modals.LoginSignupDialog
import com.example.ui.modals.ServiceDetailsDialog
import com.example.ui.screens.CategoryScreen
import com.example.ui.screens.FloatingBottomCartBar
import com.example.ui.screens.HomeScreen
import com.example.ui.theme.HomeServiceTheme
import com.example.viewmodel.HomeServiceViewModel

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      HomeServiceTheme {
        HomeServiceApp()
      }
    }
  }
}

@Composable
fun HomeServiceApp(
  viewModel: HomeServiceViewModel = viewModel(),
) {
  val state by viewModel.uiState.collectAsStateWithLifecycle()

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val isExpanded = maxWidth >= 840.dp
    val showBottomCartBar = state.cartCount > 0 && !(isExpanded && state.selectedCategory != null)

    Column(modifier = Modifier.fillMaxSize()) {
      TopStickyHeader(
        cartCount = state.cartCount,
        customerProfile = state.customerProfile,
        onLogoClick = { viewModel.navigateHome() },
        onCartClick = { viewModel.openCartSheet() },
        onLoginClick = { viewModel.openLoginModal() },
        onAdminClick = { viewModel.openAdminModal() },
      )

      Box(modifier = Modifier.weight(1f)) {
        Crossfade(
          targetState = state.selectedCategory,
          label = "home_category_crossfade",
        ) { category ->
          if (category == null) {
            HomeScreen(
              services = state.services,
              searchQuery = state.searchQuery,
              searchResults = state.searchResults,
              cartQuantities = state.cartQuantities,
              onSearchQueryChange = viewModel::onSearchQueryChange,
              onSelectCategory = viewModel::openCategory,
              onOpenCleaningHub = viewModel::openCleaningHub,
              onOpenServiceDetail = viewModel::openServiceDetail,
              onAddToCart = viewModel::addToCart,
              onIncrementCart = viewModel::incrementCart,
              onDecrementCart = viewModel::decrementCart,
              onDirectBook = viewModel::startDirectBook,
              onOpenAdmin = viewModel::openAdminModal,
              hasBottomCartBar = showBottomCartBar,
            )
          } else {
            val categoryServices = state.services.filter { it.categoryId == category.id }
            CategoryScreen(
              category = category,
              categoryServices = categoryServices,
              cartItems = state.cartItems,
              cartQuantities = state.cartQuantities,
              totalMrp = state.cartTotalMrp,
              totalPayable = state.cartTotalPayable,
              totalSavings = state.cartTotalSavings,
              onSelectCategory = viewModel::openCategory,
              onBackHome = viewModel::navigateHome,
              onViewDetails = viewModel::openServiceDetail,
              onAddToCart = viewModel::addToCart,
              onIncrementCart = viewModel::incrementCart,
              onDecrementCart = viewModel::decrementCart,
              onDirectBook = viewModel::startDirectBook,
              onProceedToBook = viewModel::startCartCheckout,
            )
          }
        }

        // Subtle Bottom-Right WhatsApp & Call Floating Quick-Contact Buttons
        FloatingContactButtons(
          extraBottomPadding = showBottomCartBar,
          modifier = Modifier.align(Alignment.BottomEnd),
        )

        // Sticky Floating Bottom Cart Bar (Mobile / Home)
        if (showBottomCartBar) {
          FloatingBottomCartBar(
            cartCount = state.cartCount,
            totalPayable = state.cartTotalPayable,
            totalSavings = state.cartTotalSavings,
            onViewCart = viewModel::openCartSheet,
            onProceedToBook = viewModel::startCartCheckout,
            modifier = Modifier.align(Alignment.BottomCenter),
          )
        }
      }
    }

    // ==================== MODALS & SHEETS ====================

    state.activeServiceDetail?.let { service ->
      ServiceDetailsDialog(
        service = service,
        quantityInCart = state.cartQuantities[service.id] ?: 0,
        onDismiss = viewModel::closeServiceDetail,
        onAddToCart = { viewModel.addToCart(service.id) },
        onBookNow = { viewModel.startDirectBook(service) },
      )
    }

    if (state.showCleaningHubModal) {
      CleaningHubDialog(
        onDismiss = viewModel::closeCleaningHub,
        onSelectCategory = viewModel::openCategory,
      )
    }

    if (state.showCartSheet) {
      CartModalSheet(
        cartItems = state.cartItems,
        totalMrp = state.cartTotalMrp,
        totalPayable = state.cartTotalPayable,
        totalSavings = state.cartTotalSavings,
        onIncrement = viewModel::incrementCart,
        onDecrement = viewModel::decrementCart,
        onProceedToBook = viewModel::startCartCheckout,
        onDismiss = viewModel::closeCartSheet,
      )
    }

    if (state.showCheckoutSheet) {
      val itemsToBook =
        if (state.directBookItem != null) {
          listOf(CartItem(state.directBookItem!!, 1))
        } else {
          state.cartItems
        }
      if (itemsToBook.isNotEmpty()) {
        CheckoutBookingDialog(
          itemsToBook = itemsToBook,
          customerProfile = state.customerProfile,
          upcomingDates = viewModel.upcomingDates(),
          validateNoidaAddress = viewModel::validateNoidaAddress,
          onConfirmBooking = { name, phone, sector, address, date, slot, payment ->
            viewModel.confirmBooking(name, phone, sector, address, date, slot, payment)
          },
          onDismiss = viewModel::closeCheckoutSheet,
        )
      }
    }

    state.activeBookingReceipt?.let { receipt ->
      BookingReceiptDialog(
        record = receipt,
        whatsAppUri = viewModel.buildWhatsAppBookingUri(receipt),
        onDismiss = viewModel::closeReceipt,
      )
    }

    if (state.showLoginModal) {
      LoginSignupDialog(
        currentProfile = state.customerProfile,
        bookings = state.bookings,
        onSaveProfile = viewModel::saveCustomerProfile,
        onLogout = viewModel::logoutCustomer,
        onOpenReceipt = viewModel::openReceipt,
        onDismiss = viewModel::closeLoginModal,
      )
    }

    if (state.showAdminModal) {
      AdminManagerModal(
        isUnlocked = state.isAdminUnlocked,
        services = state.services,
        onVerifyPin = viewModel::verifyAdminPin,
        onLockAdmin = viewModel::lockAdmin,
        onUpdateService = viewModel::updateService,
        onAddNewService = viewModel::addNewService,
        onDeleteService = viewModel::deleteService,
        onResetDefaults = viewModel::resetDefaultRateChart,
        onDismiss = viewModel::closeAdminModal,
      )
    }
  }
}
