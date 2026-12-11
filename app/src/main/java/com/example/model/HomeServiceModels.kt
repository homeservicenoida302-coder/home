package com.example.model

enum class ServiceCategory(
  val id: String,
  val displayName: String,
  val shortName: String,
  val subtitle: String,
  val promoTag: String? = null,
) {
  KITCHEN_CLEANING(
    id = "kitchen_cleaning",
    displayName = "Kitchen Cleaning",
    shortName = "Kitchen",
    subtitle = "11 Specialized Divisions • Complete Degreasing & Sanitization",
    promoTag = "40% OFF COMBO",
  ),
  BATHROOM_BALCONY(
    id = "bathroom_balcony",
    displayName = "Bathroom & Balcony Cleaning",
    shortName = "Bathroom",
    subtitle = "Hard-Water Stain Removal, Descaling & Disinfection",
    promoTag = "POPULAR",
  ),
  SOFA_CARPET_MATTRESS(
    id = "sofa_carpet_mattress",
    displayName = "Sofa, Mattress & Carpet Cleaning",
    shortName = "Sofa & Bed",
    subtitle = "Deep Vacuuming, Shampoo Extraction & Allergen Removal",
    promoTag = "UP TO 45% OFF",
  ),
  PLUMBER(
    id = "plumber",
    displayName = "Plumber Service",
    shortName = "Plumber",
    subtitle = "Tap Repair, Faucet Mixture, Leakage & Pressure Fix",
  ),
  AC_APPLIANCES(
    id = "ac_appliances",
    displayName = "AC & Appliances Repair",
    shortName = "AC & Repair",
    subtitle = "Split/Window AC Jet Service, Gas Check & Washing Machine Repair",
    promoTag = "UP TO 40% OFF",
  ),
  ELECTRICIAN(
    id = "electrician",
    displayName = "Electrician",
    shortName = "Electrician",
    subtitle = "Switchboard, Fan, MCB & Home Wiring Solutions",
  ),
  CARPENTER(
    id = "carpenter",
    displayName = "Carpenter",
    shortName = "Carpenter",
    subtitle = "Door Lock, Hinges, Drawer Channel & Woodwork Repair",
  ),
  HOME_PAINTING(
    id = "home_painting",
    displayName = "Home Painting",
    shortName = "Painting",
    subtitle = "Interior Touch-Up, Wall Putty & Expert Paint Consultation",
  );

  companion object {
    fun fromId(id: String): ServiceCategory =
      entries.firstOrNull { it.id == id } ?: KITCHEN_CLEANING
  }
}

data class ServiceItem(
  val id: String,
  val categoryId: String,
  val title: String,
  val price: Int,
  val mrp: Int,
  val duration: String,
  val bullets: List<String>,
  val inclusions: List<String>,
  val exclusions: List<String>,
  val imageUrl: String = "",
  val fallbackKey: String = "kitchen",
  val badgeLabel: String? = null,
) {
  val savings: Int
    get() = (mrp - price).coerceAtLeast(0)

  val savingsBadge: String
    get() = if (savings > 0) "₹$savings OFF" else "BEST RATE"
}

data class CartItem(
  val service: ServiceItem,
  val quantity: Int,
) {
  val lineTotal: Int
    get() = service.price * quantity

  val lineMrp: Int
    get() = service.mrp * quantity

  val lineSavings: Int
    get() = (service.mrp - service.price).coerceAtLeast(0) * quantity
}

data class CustomerProfile(
  val fullName: String,
  val phone: String,
  val noidaSector: String,
  val addressLine: String,
)

enum class PaymentMethod(val title: String, val subtitle: String) {
  PAY_AFTER_SERVICE("Pay After Service / COD", "Cash or UPI after technician completes job"),
  UPI_QR("UPI / QR Code Payment", "GPay, PhonePe, Paytm or BHIM UPI"),
  ONLINE_CARD("Online Card / NetBanking", "Visa, Mastercard, RuPay or NetBanking"),
}

data class BookingRecord(
  val bookingId: String,
  val customerName: String,
  val phone: String,
  val noidaSector: String,
  val fullAddress: String,
  val preferredDate: String,
  val timeSlot: String,
  val paymentMethod: PaymentMethod,
  val items: List<CartItem>,
  val totalMrp: Int,
  val totalPayable: Int,
  val totalSavings: Int,
  val createdAtLabel: String,
)
