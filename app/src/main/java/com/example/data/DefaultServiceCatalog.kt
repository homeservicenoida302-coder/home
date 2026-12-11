package com.example.data

import com.example.model.ServiceCategory
import com.example.model.ServiceItem

object BrandInfo {
  const val WEBSITE_NAME = "Home Service"
  const val OWNER_NAME = "Shailendra Rajput"
  const val PHONE_DISPLAY = "+91 9569841887"
  const val PHONE_RAW = "9569841887"
  const val PHONE_URI = "tel:+919569841887"
  const val WHATSAPP_BASE = "https://wa.me/919569841887"
  const val EMAIL = "homeservicenoida302@gmail.com"
  const val ADDRESS =
    "S/O: Maharam, Village Dharmaipurwa, Satoura, PO: Sataura, Dist: Kannauj, Uttar Pradesh - 209731"
  const val SERVICE_AREA_BADGE = "Service Available Only in Noida, UP"
  const val ADMIN_PIN = "1234"

  val noidaSectors =
    listOf(
      "Sector 15, Noida",
      "Sector 18, Noida",
      "Sector 22, Noida",
      "Sector 34, Noida",
      "Sector 37, Noida",
      "Sector 44, Noida",
      "Sector 50, Noida",
      "Sector 52, Noida",
      "Sector 62, Noida",
      "Sector 63, Noida",
      "Sector 75, Noida",
      "Sector 76, Noida",
      "Sector 78, Noida",
      "Sector 104, Noida",
      "Sector 110, Noida",
      "Sector 120, Noida",
      "Sector 137, Noida",
      "Sector 142, Noida",
      "Noida Extension (Greater Noida West)",
      "Other Noida Sector (UP)",
    )

  val timeSlots =
    listOf(
      "09:00 AM – 11:00 AM",
      "11:00 AM – 01:00 PM",
      "01:00 PM – 03:00 PM",
      "03:00 PM – 05:00 PM",
      "05:00 PM – 07:00 PM",
    )
}

object DefaultServiceCatalog {

  private const val IMG_KITCHEN =
    "https://images.unsplash.com/photo-1556911220-bff31c812dba?auto=format&fit=crop&w=600&q=80"
  private const val IMG_CHIMNEY =
    "https://images.unsplash.com/photo-1584622650111-993a426fbf0a?auto=format&fit=crop&w=600&q=80"
  private const val IMG_BATHROOM =
    "https://images.unsplash.com/photo-1584622781564-1d987f7333c1?auto=format&fit=crop&w=600&q=80"
  private const val IMG_SOFA =
    "https://images.unsplash.com/photo-1555041469-a586c61ea9bc?auto=format&fit=crop&w=600&q=80"
  private const val IMG_BED =
    "https://images.unsplash.com/photo-1616594039964-ae9021a400a0?auto=format&fit=crop&w=600&q=80"
  private const val IMG_PLUMBER =
    "https://images.unsplash.com/photo-1585704032915-c3400ca199e7?auto=format&fit=crop&w=600&q=80"
  private const val IMG_AC =
    "https://images.unsplash.com/photo-1621905251189-08b45d6a269e?auto=format&fit=crop&w=600&q=80"
  private const val IMG_ELECTRICIAN =
    "https://images.unsplash.com/photo-1621905252507-b35492cc74b4?auto=format&fit=crop&w=600&q=80"
  private const val IMG_CARPENTER =
    "https://images.unsplash.com/photo-1504148455328-c376907d081c?auto=format&fit=crop&w=600&q=80"
  private const val IMG_PAINTING =
    "https://images.unsplash.com/photo-1589939705384-5185137a7f0f?auto=format&fit=crop&w=600&q=80"

  val services: List<ServiceItem> =
    listOf(
      // ================= 1. KITCHEN CLEANING (11 DIVISIONS) =================
      ServiceItem(
        id = "kc_all_combo",
        categoryId = ServiceCategory.KITCHEN_CLEANING.id,
        title = "All Kitchen Deep Cleaning (Complete Full Kitchen Package - 40% OFF)",
        price = 1500,
        mrp = 2500,
        duration = "3 – 3.5 hrs",
        badgeLabel = "40% OFF COMBO",
        bullets =
          listOf(
            "Complete degreasing of chimney, stove, hob & wall tiles",
            "Interior & exterior cleaning of all cabinets, drawers & shelves",
            "Sink, tap, exhaust fan & window mesh oil stain removal",
            "Fridge, microwave & OTG exterior wipe & sanitization",
          ),
        inclusions =
          listOf(
            "2 trained Noida cleaning specialists with eco-safe degreasers",
            "Chimney outer hood, baffle filter & oil collector tray wash",
            "Cabinet exterior & empty interior degreasing",
            "Countertop, backsplash tiles, sink & drain sanitization",
            "Appliance exterior wiping (fridge, microwave, RO, mixer)",
          ),
        exclusions =
          listOf(
            "Dismantling of built-in chimney motor internals",
            "Heavy structural repair or granite re-polishing with diamond pads",
            "Customer to empty fragile utensils from cabinets prior to start",
          ),
        imageUrl = IMG_KITCHEN,
        fallbackKey = "kitchen",
      ),
      ServiceItem(
        id = "kc_classic",
        categoryId = ServiceCategory.KITCHEN_CLEANING.id,
        title = "Classic Kitchen Cleaning",
        price = 499,
        mrp = 799,
        duration = "75 – 90 mins",
        bullets =
          listOf(
            "Platform, gas stove, sink & backsplash tile degreasing",
            "Exterior wiping of kitchen cabinets & appliances",
            "Floor scrubbing & drain odor neutralization",
            "Food-safe antibacterial spray sanitization",
          ),
        inclusions =
          listOf(
            "Countertop & stove top scrubbing",
            "Wall tile splash-zone oil removal",
            "Cabinet door & handle exterior degreasing",
            "Floor mopping with disinfectant",
          ),
        exclusions =
          listOf(
            "Inside of cabinets & chimney filter soaking",
            "Inside of refrigerator or microwave",
          ),
        imageUrl = IMG_KITCHEN,
        fallbackKey = "kitchen",
      ),
      ServiceItem(
        id = "kc_chimney",
        categoryId = ServiceCategory.KITCHEN_CLEANING.id,
        title = "Chimney Deep Cleaning (Wall Mount & Island)",
        price = 450,
        mrp = 699,
        duration = "60 mins",
        bullets =
          listOf(
            "Hot-water & heavy degreaser soak for baffle/mesh filters",
            "Complete suction hood & oil tray grease removal",
            "Glass/stainless exterior streak-free polishing",
            "Improves suction efficiency & removes smoke odor",
          ),
        inclusions =
          listOf(
            "Filter removal, soaking, scrubbing & drying",
            "Outer body, control panel & light glass cleaning",
            "Oil collector cup cleaning",
          ),
        exclusions =
          listOf(
            "Motor coil rewinding or PCB replacement",
            "Duct pipe replacement",
          ),
        imageUrl = IMG_CHIMNEY,
        fallbackKey = "kitchen",
      ),
      ServiceItem(
        id = "kc_fridge",
        categoryId = ServiceCategory.KITCHEN_CLEANING.id,
        title = "Fridge Deep Cleaning (Interior & Exterior)",
        price = 450,
        mrp = 649,
        duration = "45 – 60 mins",
        bullets =
          listOf(
            "Removal & washing of all glass shelves, crisper & door racks",
            "Freezer defrosting wipe & rubber gasket mold cleaning",
            "Odor-neutralizing food-grade interior sanitization",
            "Exterior body & handle buffing",
          ),
        inclusions =
          listOf(
            "Single, double-door or side-by-side fridge interior wash",
            "Rubber door seal deep cleaning",
            "Food-safe lemon/vinegar deodorizing finish",
          ),
        exclusions = listOf("Compressor or thermostat repair"),
        imageUrl = IMG_KITCHEN,
        fallbackKey = "kitchen",
      ),
      ServiceItem(
        id = "kc_microwave",
        categoryId = ServiceCategory.KITCHEN_CLEANING.id,
        title = "Microwave & OTG Deep Cleaning",
        price = 450,
        mrp = 599,
        duration = "40 mins",
        bullets =
          listOf(
            "Baked-on grease & carbon splatter softening via steam/degreaser",
            "Turntable tray, roller ring & grill rack thorough wash",
            "Ventilation louvers & glass door stain removal",
            "Deodorizing wipe leaving zero chemical residue",
          ),
        inclusions =
          listOf(
            "Interior cavity degreasing",
            "Glass turntable & rack wash",
            "Touchpad & outer body wipe",
          ),
        exclusions = listOf("Magnetron or heating coil repair"),
        imageUrl = IMG_KITCHEN,
        fallbackKey = "kitchen",
      ),
      ServiceItem(
        id = "kc_gas_stove",
        categoryId = ServiceCategory.KITCHEN_CLEANING.id,
        title = "Gas Stove & 4-Burner Hob Degreasing",
        price = 450,
        mrp = 599,
        duration = "45 mins",
        bullets =
          listOf(
            "Brass burner ring & drip tray carbon-soot descaling",
            "Toughened glass/steel top oil film removal",
            "Knobs, pan supports & ignition area detailed cleaning",
            "Restores uniform blue flame efficiency",
          ),
        inclusions =
          listOf(
            "2, 3, or 4-burner stove or built-in hob cleaning",
            "Pan support & burner cap scrubbing",
            "Knob & bevel edge degreasing",
          ),
        exclusions = listOf("Gas valve or pipeline leakage repair"),
        imageUrl = IMG_KITCHEN,
        fallbackKey = "kitchen",
      ),
      ServiceItem(
        id = "kc_cabinets",
        categoryId = ServiceCategory.KITCHEN_CLEANING.id,
        title = "Kitchen Cabinets & Drawers Cleaning",
        price = 499,
        mrp = 749,
        duration = "60 – 75 mins",
        bullets =
          listOf(
            "Modular cabinet doors, handles & overhead loft wiping",
            "Cutlery tray & tandem drawer interior crumb/oil cleanup",
            "Safe for laminate, acrylic, PU & wooden finishes",
            "Anti-cockroach hygiene finish along hinges",
          ),
        inclusions =
          listOf(
            "All upper & lower modular cabinets exterior & interior",
            "Drawer channels & handles wipe-down",
          ),
        exclusions = listOf("Unloading/reloading heavy utensils"),
        imageUrl = IMG_KITCHEN,
        fallbackKey = "kitchen",
      ),
      ServiceItem(
        id = "kc_wall_tiles",
        categoryId = ServiceCategory.KITCHEN_CLEANING.id,
        title = "Kitchen Wall Tiles & Oil Stain Removal",
        price = 499,
        mrp = 749,
        duration = "60 mins",
        bullets =
          listOf(
            "Sticky cooking oil & masala stain removal from backsplash tiles",
            "Grout line scrubbing to restore original tile brightness",
            "Non-acidic formula safe for glossy & matte ceramic tiles",
            "Leaves walls clean, bright & non-sticky",
          ),
        inclusions =
          listOf(
            "Full kitchen dado/backsplash tile degreasing",
            "Grout joint brush cleaning",
          ),
        exclusions = listOf("Re-grouting of cracked or missing tiles"),
        imageUrl = IMG_KITCHEN,
        fallbackKey = "kitchen",
      ),
      ServiceItem(
        id = "kc_sink_tap",
        categoryId = ServiceCategory.KITCHEN_CLEANING.id,
        title = "Sink, Tap & Drain Descaling & Sanitization",
        price = 450,
        mrp = 599,
        duration = "40 mins",
        bullets =
          listOf(
            "Hard-water limescale removal from steel sink & chrome faucet",
            "Drain coupling & waste pipe grease flushing",
            "Antibacterial sanitization to eliminate sink odors",
            "Polished smudge-free steel finish",
          ),
        inclusions =
          listOf(
            "Single/double bowl sink scrubbing & descaling",
            "Faucet aerator & drain trap cleanup",
          ),
        exclusions = listOf("Replacement of broken sink coupling or tap"),
        imageUrl = IMG_KITCHEN,
        fallbackKey = "kitchen",
      ),
      ServiceItem(
        id = "kc_countertop",
        categoryId = ServiceCategory.KITCHEN_CLEANING.id,
        title = "Kitchen Countertop & Platform Polishing",
        price = 450,
        mrp = 599,
        duration = "45 mins",
        bullets =
          listOf(
            "Deep stain lifting on granite, quartz or marble slabs",
            "Edge molding & silicon joint corner detailing",
            "Food-safe surface gloss & protective buffing",
            "Removes turmeric, tea & oil rings",
          ),
        inclusions =
          listOf(
            "Main cooking & prep countertop deep scrub & buff",
            "Silicone corner & backsplash seam cleaning",
          ),
        exclusions = listOf("Machine diamond grinding for deep cracks"),
        imageUrl = IMG_KITCHEN,
        fallbackKey = "kitchen",
      ),
      ServiceItem(
        id = "kc_exhaust",
        categoryId = ServiceCategory.KITCHEN_CLEANING.id,
        title = "Kitchen Exhaust Fan & Window Mesh Cleaning",
        price = 450,
        mrp = 599,
        duration = "45 mins",
        bullets =
          listOf(
            "Thick grease & dust removal from exhaust fan blades & louvers",
            "Kitchen window glass, track & mosquito mesh degreasing",
            "Improves airflow & kitchen ventilation",
            "Zero-mess drop-cloth protection during work",
          ),
        inclusions =
          listOf(
            "Exhaust fan blades, frame & grill degreasing",
            "Window panes, aluminum channels & wire mesh wash",
          ),
        exclusions = listOf("Electrical motor repair or exterior high-rise facade"),
        imageUrl = IMG_KITCHEN,
        fallbackKey = "kitchen",
      ),

      // ================= 2. BATHROOM & BALCONY CLEANING =================
      ServiceItem(
        id = "bb_single",
        categoryId = ServiceCategory.BATHROOM_BALCONY.id,
        title = "Bathroom Deep Cleaning (Single)",
        price = 450,
        mrp = 649,
        duration = "60 mins",
        bullets =
          listOf(
            "Hard-water scale removal from tiles, floor, shower & taps",
            "WC pot, washbasin & mirror sparkling sanitization",
            "Glass partition soap-scum removal",
            "Exhaust fan, door & geyser exterior dusting",
          ),
        inclusions =
          listOf(
            "Floor & wall scrubbing up to reachable height",
            "Chrome fittings polishing & drain trap cleaning",
          ),
        exclusions = listOf("Permanent acid-burn marks or cracked grout repair"),
        imageUrl = IMG_BATHROOM,
        fallbackKey = "bathroom",
      ),
      ServiceItem(
        id = "bb_movein",
        categoryId = ServiceCategory.BATHROOM_BALCONY.id,
        title = "Move-in Bathroom Cleaning Service",
        price = 489,
        mrp = 649,
        duration = "75 mins",
        bullets =
          listOf(
            "Heavy-duty descaling for vacant or newly shifted Noida flats",
            "Paint droplet, cement haze & rust stain removal",
            "Complete disinfection of commode, tiles & vanity cabinets",
            "Ready-to-use hygienic finish",
          ),
        inclusions =
          listOf(
            "Empty bathroom intensive floor, wall & ceiling corner cleaning",
            "Vanity cabinet interior/exterior wipe",
          ),
        exclusions = listOf("Plumbing repair or broken tile replacement"),
        imageUrl = IMG_BATHROOM,
        fallbackKey = "bathroom",
      ),
      ServiceItem(
        id = "bb_two",
        categoryId = ServiceCategory.BATHROOM_BALCONY.id,
        title = "Deep Bathroom Cleaning - 2 Bathrooms",
        price = 809,
        mrp = 1549,
        duration = "1.5 – 2 hrs",
        badgeLabel = "VALUE COMBO",
        bullets =
          listOf(
            "Complete deep cleaning of 2 bathrooms in one visit",
            "Hard-water tile descaling & mirror/glass shine",
            "Sanitized WC, basin, shower head & chrome taps",
            "Save ₹740 compared to MRP",
          ),
        inclusions =
          listOf(
            "Full sanitization of 2 standard bathrooms",
            "All fixtures, mirrors, exhaust fans & floor traps",
          ),
        exclusions = listOf("Bathtub/jacuzzi motor servicing"),
        imageUrl = IMG_BATHROOM,
        fallbackKey = "bathroom",
      ),
      ServiceItem(
        id = "bb_three",
        categoryId = ServiceCategory.BATHROOM_BALCONY.id,
        title = "Deep Bathroom Cleaning - 3 Bathrooms",
        price = 1229,
        mrp = 2329,
        duration = "2.5 – 3 hrs",
        badgeLabel = "BEST DEAL",
        bullets =
          listOf(
            "Ideal for 3BHK/4BHK Noida apartments & villas",
            "Intensive stain, mold & soap-scum removal across 3 bathrooms",
            "2 trained technicians with commercial scrubbers",
            "Save ₹1,100 compared to MRP",
          ),
        inclusions =
          listOf(
            "Full deep cleaning of 3 bathrooms",
            "Chrome descaling, glass polishing & drain cleaning",
          ),
        exclusions = listOf("High ceiling false-ceiling painting"),
        imageUrl = IMG_BATHROOM,
        fallbackKey = "bathroom",
      ),
      ServiceItem(
        id = "bb_balcony_small",
        categoryId = ServiceCategory.BATHROOM_BALCONY.id,
        title = "Small Balcony Deep Cleaning (Up to 50 sqft)",
        price = 349,
        mrp = 649,
        duration = "40 mins",
        bullets =
          listOf(
            "Pigeon dropping, dust & moss scrubbing from floor tiles",
            "Glass/metal railing & sliding door track cleaning",
            "Drain outlet clearing & antibacterial wash",
            "Safe for potted plant surroundings",
          ),
        inclusions =
          listOf(
            "Balcony floor, parapet wall & railing wash",
            "Sliding door channel vacuum & wipe",
          ),
        exclusions = listOf("Exterior facade wall beyond safety reach"),
        imageUrl = IMG_BATHROOM,
        fallbackKey = "bathroom",
      ),
      ServiceItem(
        id = "bb_balcony_med",
        categoryId = ServiceCategory.BATHROOM_BALCONY.id,
        title = "Medium Balcony Deep Cleaning (51–100 sqft)",
        price = 549,
        mrp = 1249,
        duration = "60 mins",
        bullets =
          listOf(
            "Heavy grime, bird stain & rainwater residue removal",
            "Full floor scrubbing, glass railing & grill detailing",
            "Sliding door mesh & bottom track cleaning",
            "Outdoor furniture surface wipe-down",
          ),
        inclusions =
          listOf(
            "51–100 sqft balcony floor, wall & railing wash",
            "Balcony drain & mesh cleaning",
          ),
        exclusions = listOf("High-rise outer glass facade rappelling"),
        imageUrl = IMG_BATHROOM,
        fallbackKey = "bathroom",
      ),

      // ================= 3. SOFA, MATTRESS, CARPET & HEADBOARD =================
      ServiceItem(
        id = "sc_sofa_3",
        categoryId = ServiceCategory.SOFA_CARPET_MATTRESS.id,
        title = "3 Seater Sofa Deep Cleaning",
        price = 349,
        mrp = 649,
        duration = "45 mins",
        badgeLabel = "UP TO 45% OFF",
        bullets =
          listOf(
            "Dry HEPA vacuuming to remove deep-seated dust & mites",
            "Fabric-safe foam shampooing & stain spotting",
            "Injection-extraction moisture suction for faster drying",
            "Deodorized & fresh upholstery finish",
          ),
        inclusions =
          listOf(
            "3-seater fabric or leatherette sofa deep clean",
            "Armrests, backrest & seat crevices",
          ),
        exclusions = listOf("Old ink/bleach dye damage"),
        imageUrl = IMG_SOFA,
        fallbackKey = "upholstery",
      ),
      ServiceItem(
        id = "sc_sofa_4",
        categoryId = ServiceCategory.SOFA_CARPET_MATTRESS.id,
        title = "4 Seater Sofa Deep Cleaning",
        price = 429,
        mrp = 749,
        duration = "55 mins",
        bullets =
          listOf(
            "4-stage dry vacuum, shampoo scrub, extraction & sanitization",
            "Removes food spills, sweat marks & pet hair",
            "Gentle pH-neutral upholstery cleaner",
            "Dries within 3–4 hours under fan",
          ),
        inclusions = listOf("4-seater sofa complete deep wash & extraction"),
        exclusions = listOf("Cushion cover laundering in machine"),
        imageUrl = IMG_SOFA,
        fallbackKey = "upholstery",
      ),
      ServiceItem(
        id = "sc_sofa_5",
        categoryId = ServiceCategory.SOFA_CARPET_MATTRESS.id,
        title = "5 Seater Sofa Deep Cleaning",
        price = 539,
        mrp = 949,
        duration = "65 mins",
        bullets =
          listOf(
            "Ideal for L-shaped or 3+1+1 living room sofa sets",
            "Deep dust-mite vacuuming & foam shampoo extraction",
            "Targeted spot treatment for coffee/oil marks",
            "Fabric-safe sanitization",
          ),
        inclusions = listOf("5-seater sofa full extraction & deodorizing"),
        exclusions = listOf("Permanent dye/bleach stains"),
        imageUrl = IMG_SOFA,
        fallbackKey = "upholstery",
      ),
      ServiceItem(
        id = "sc_sofa_6",
        categoryId = ServiceCategory.SOFA_CARPET_MATTRESS.id,
        title = "6 Seater Sofa Deep Cleaning",
        price = 619,
        mrp = 1149,
        duration = "75 mins",
        bullets =
          listOf(
            "Complete 6-seat sectional/corner sofa restoration",
            "Industrial vacuuming + wet extraction machine",
            "Safe for kids & pets with non-toxic solutions",
            "Restores fabric brightness & softness",
          ),
        inclusions = listOf("6-seater sofa thorough vacuum, shampoo & suction"),
        exclusions = listOf("Torn fabric stitching repair"),
        imageUrl = IMG_SOFA,
        fallbackKey = "upholstery",
      ),
      ServiceItem(
        id = "sc_sofa_7",
        categoryId = ServiceCategory.SOFA_CARPET_MATTRESS.id,
        title = "7 Seater Sofa Deep Cleaning",
        price = 719,
        mrp = 1349,
        duration = "90 mins",
        bullets =
          listOf(
            "Full 7-seater living room upholstery deep sanitization",
            "Multi-step dust extraction, foam brushing & wet suction",
            "Eliminates odors, allergens & everyday grime",
            "Save ₹630 on MRP",
          ),
        inclusions = listOf("7-seater sofa complete deep cleaning"),
        exclusions = listOf("Loose throw cushions (booked separately)"),
        imageUrl = IMG_SOFA,
        fallbackKey = "upholstery",
      ),
      ServiceItem(
        id = "sc_sofa_cum_bed",
        categoryId = ServiceCategory.SOFA_CARPET_MATTRESS.id,
        title = "Sofa Cum Bed Deep Cleaning",
        price = 849,
        mrp = 1129,
        duration = "75 mins",
        bullets =
          listOf(
            "Cleaned in both folded sofa & unfolded bed positions",
            "Deep crevice dust extraction & fabric shampooing",
            "Stain & odor neutralization",
            "Hygienic finish for daily sleeping & seating",
          ),
        inclusions = listOf("Sofa cum bed full upholstery & pull-out mattress clean"),
        exclusions = listOf("Folding metal hinge repair"),
        imageUrl = IMG_BED,
        fallbackKey = "upholstery",
      ),
      ServiceItem(
        id = "sc_upholstered_bed",
        categoryId = ServiceCategory.SOFA_CARPET_MATTRESS.id,
        title = "Upholstered Double Bed & Mattress Deep Cleaning",
        price = 1149,
        mrp = 1649,
        duration = "90 mins",
        badgeLabel = "UP TO 45% OFF",
        bullets =
          listOf(
            "Fabric headboard, side rails & footboard deep shampooing",
            "Both-side mattress vacuuming, steam/foam sanitization",
            "Removes dust mites, sweat patches & allergens",
            "Featured Exclusive Offer in Noida",
          ),
        inclusions =
          listOf(
            "Upholstered bed frame + double mattress deep cleaning",
            "Headboard tufting detailed vacuum & extraction",
          ),
        exclusions = listOf("Under-bed hydraulic storage box emptying"),
        imageUrl = IMG_BED,
        fallbackKey = "upholstery",
      ),
      ServiceItem(
        id = "sc_mattress_single",
        categoryId = ServiceCategory.SOFA_CARPET_MATTRESS.id,
        title = "Single Bed Mattress Cleaning",
        price = 269,
        mrp = 449,
        duration = "35 mins",
        bullets =
          listOf(
            "High-power dust mite & dead-skin vacuuming",
            "Foam sanitization & gentle wet extraction",
            "Spot stain lightening & fresh deodorizing",
            "Safe for memory foam, spring & coir mattresses",
          ),
        inclusions = listOf("Both sides single mattress vacuum & sanitization"),
        exclusions = listOf("100% removal of years-old oxidized blood/urine stains"),
        imageUrl = IMG_BED,
        fallbackKey = "upholstery",
      ),
      ServiceItem(
        id = "sc_mattress_double",
        categoryId = ServiceCategory.SOFA_CARPET_MATTRESS.id,
        title = "Double Bed Mattress Cleaning",
        price = 529,
        mrp = 770,
        duration = "50 mins",
        bullets =
          listOf(
            "Queen/King double mattress deep allergen extraction",
            "Low-moisture foam shampooing for quick drying",
            "Kills odor-causing bacteria & refreshes fabric",
            "Clean protective handling",
          ),
        inclusions = listOf("Top, bottom & side borders of double mattress"),
        exclusions = listOf("Mattress cover stitching or zipper fix"),
        imageUrl = IMG_BED,
        fallbackKey = "upholstery",
      ),
      ServiceItem(
        id = "sc_carpet_small",
        categoryId = ServiceCategory.SOFA_CARPET_MATTRESS.id,
        title = "Small Carpet Deep Cleaning (25–50 sq ft)",
        price = 439,
        mrp = 849,
        duration = "45 mins",
        bullets =
          listOf(
            "Deep pile vacuuming to extract embedded grit & pet hair",
            "Rotary brush shampooing & hot/cold extraction",
            "Revives carpet fiber softness & color vibrancy",
            "Anti-allergen odor treatment",
          ),
        inclusions = listOf("25–50 sq ft rug or carpet on-site deep wash"),
        exclusions = listOf("Antique silk/Persian hand-woven dry-clean"),
        imageUrl = IMG_SOFA,
        fallbackKey = "upholstery",
      ),
      ServiceItem(
        id = "sc_carpet_med",
        categoryId = ServiceCategory.SOFA_CARPET_MATTRESS.id,
        title = "Medium Carpet Deep Cleaning (50–100 sq ft)",
        price = 549,
        mrp = 999,
        duration = "60 mins",
        bullets =
          listOf(
            "Living room rug deep dust extraction & foam wash",
            "Stain pre-treatment & powerful wet vacuum suction",
            "Zero sticky shampoo residue left behind",
            "Save ₹450 compared to MRP",
          ),
        inclusions = listOf("50–100 sq ft carpet deep cleaning at your Noida home"),
        exclusions = listOf("Edge binding or fringe weaving"),
        imageUrl = IMG_SOFA,
        fallbackKey = "upholstery",
      ),
      ServiceItem(
        id = "sc_cushions",
        categoryId = ServiceCategory.SOFA_CARPET_MATTRESS.id,
        title = "Cushions Cleaning (5 pcs)",
        price = 90,
        mrp = 200,
        duration = "20 mins",
        bullets =
          listOf(
            "Set of 5 sofa throw cushions vacuumed & foam-cleaned",
            "Removes dust, sweat & food spots",
            "Fast-drying fabric-safe sanitizer",
            "Ideal add-on with sofa cleaning",
          ),
        inclusions = listOf("5 standard sofa cushions deep cleaning"),
        exclusions = listOf("Feather/down insert machine washing"),
        imageUrl = IMG_SOFA,
        fallbackKey = "upholstery",
      ),

      // ================= 4. PLUMBER SERVICE =================
      ServiceItem(
        id = "pl_tap_repair",
        categoryId = ServiceCategory.PLUMBER.id,
        title = "Tap Repair",
        price = 49,
        mrp = 149,
        duration = "25 mins",
        bullets =
          listOf(
            "Fixes dripping tap, loose spindle or worn-out washer",
            "Covers kitchen, bathroom & balcony bib taps",
            "Quick 25-minute visit across Noida",
            "30-day workmanship assurance",
          ),
        inclusions = listOf("Inspection & repair of 1 leaking or jammed tap"),
        exclusions = listOf("Cost of spare spindle/cartridge if replacement needed"),
        imageUrl = IMG_PLUMBER,
        fallbackKey = "ac",
      ),
      ServiceItem(
        id = "pl_tap_install",
        categoryId = ServiceCategory.PLUMBER.id,
        title = "Tap Installation",
        price = 49,
        mrp = 149,
        duration = "25 mins",
        bullets =
          listOf(
            "Leak-proof installation of new wall or basin tap",
            "Includes Teflon sealing & pressure check",
            "Compatible with Jaquar, Hindware, Cera & standard taps",
            "Clean finish with zero tile damage",
          ),
        inclusions = listOf("Installation of 1 customer-provided tap"),
        exclusions = listOf("New tap or extension nipple hardware cost"),
        imageUrl = IMG_PLUMBER,
        fallbackKey = "ac",
      ),
      ServiceItem(
        id = "pl_tap_replace",
        categoryId = ServiceCategory.PLUMBER.id,
        title = "Tap Replacement",
        price = 99,
        mrp = 149,
        duration = "30 mins",
        bullets =
          listOf(
            "Safe removal of rusted/broken old tap & fitting new unit",
            "Thread cleaning & leak-tested sealing",
            "Prevents wall-thread damage during removal",
            "Verified Noida plumber",
          ),
        inclusions = listOf("Uninstall old tap + install new tap (1 point)"),
        exclusions = listOf("Concealed wall pipe breaking if thread snapped inside"),
        imageUrl = IMG_PLUMBER,
        fallbackKey = "ac",
      ),
      ServiceItem(
        id = "pl_low_pressure",
        categoryId = ServiceCategory.PLUMBER.id,
        title = "Fix Low Water Pressure",
        price = 149,
        mrp = 249,
        duration = "45 mins",
        bullets =
          listOf(
            "Aerator, angle-cock & sediment blockage clearing",
            "Shower head & inlet line scale flushing",
            "Diagnoses overhead tank valve & air-lock issues",
            "Restores smooth steady water flow",
          ),
        inclusions = listOf("Pressure diagnosis & blockage cleaning for 1 bathroom/point"),
        exclusions = listOf("Booster pump purchase or concealed pipe re-routing"),
        imageUrl = IMG_PLUMBER,
        fallbackKey = "ac",
      ),
      ServiceItem(
        id = "pl_mixer_repair",
        categoryId = ServiceCategory.PLUMBER.id,
        title = "Water Mixture Faucet Repair",
        price = 199,
        mrp = 249,
        duration = "45 mins",
        bullets =
          listOf(
            "Repairs hot/cold wall mixer, diverter or basin mixer drip",
            "Cartridge cleaning, O-ring seal & lever tightening",
            "Precision tools to protect chrome plating",
            "Tested for hot & cold flow balance",
          ),
        inclusions = listOf("Repair of 1 wall/basin/sink mixture faucet"),
        exclusions = listOf("Brand-specific ceramic cartridge spare cost"),
        imageUrl = IMG_PLUMBER,
        fallbackKey = "ac",
      ),
      ServiceItem(
        id = "pl_mixer_install",
        categoryId = ServiceCategory.PLUMBER.id,
        title = "Water Mixture Faucet Installation",
        price = 349,
        mrp = 449,
        duration = "60 mins",
        bullets =
          listOf(
            "Complete alignment & fitting of hot/cold wall or sink mixer",
            "Includes eccentric leg-bend adjustment & flange sealing",
            "Zero-leak pressure check on both hot & cold lines",
            "Clean, level chrome mounting",
          ),
        inclusions = listOf("Installation of 1 wall or deck-mount mixer faucet"),
        exclusions = listOf("Faucet hardware & tile cutting"),
        imageUrl = IMG_PLUMBER,
        fallbackKey = "ac",
      ),

      // ================= 5. AC & APPLIANCES REPAIR =================
      ServiceItem(
        id = "ac_service_repair",
        categoryId = ServiceCategory.AC_APPLIANCES.id,
        title = "AC Repair and Service",
        price = 449,
        mrp = 749,
        duration = "60 mins",
        badgeLabel = "UP TO 40% OFF",
        bullets =
          listOf(
            "High-pressure foam jet cleaning of indoor & outdoor coils",
            "Filter wash, drain pipe flushing & cooling check",
            "Gas pressure inspection & thermostat diagnostics",
            "Covers Split & Window ACs across Noida",
          ),
        inclusions =
          listOf(
            "Complete jet-pump service with waterproof jacket",
            "Airflow, coil temperature & amp-draw check",
          ),
        exclusions = listOf("Refrigerant gas refill or PCB spare parts"),
        imageUrl = IMG_AC,
        fallbackKey = "ac",
      ),
      ServiceItem(
        id = "app_washing_machine",
        categoryId = ServiceCategory.AC_APPLIANCES.id,
        title = "Washing Machine Repair",
        price = 349,
        mrp = 549,
        duration = "45 – 60 mins",
        bullets =
          listOf(
            "Fixes spin/drain issues, error codes & heavy vibration",
            "Covers Top-Load, Front-Load & Semi-Automatic models",
            "Inlet filter & drain pump check included",
            "30-day service warranty on labor",
          ),
        inclusions = listOf("Full diagnostic visit & minor repair adjustment"),
        exclusions = listOf("Motor, drum bearing or PCB replacement spares"),
        imageUrl = IMG_AC,
        fallbackKey = "ac",
      ),

      // ================= 6. ELECTRICIAN =================
      ServiceItem(
        id = "el_switch_fan",
        categoryId = ServiceCategory.ELECTRICIAN.id,
        title = "Electrician Visit & Switch/Fan Repair",
        price = 149,
        mrp = 249,
        duration = "30 – 45 mins",
        bullets =
          listOf(
            "Fixes faulty switches, sockets, regulators & ceiling fans",
            "Includes capacitor check, loose wiring tightening & testing",
            "Safety-certified Noida electricians",
            "Transparent upfront spare quote if needed",
          ),
        inclusions = listOf("Technician visit + repair of 1 switchboard or fan point"),
        exclusions = listOf("New switches, capacitors or concealed wiring material"),
        imageUrl = IMG_ELECTRICIAN,
        fallbackKey = "ac",
      ),

      // ================= 7. CARPENTER =================
      ServiceItem(
        id = "cp_door_lock",
        categoryId = ServiceCategory.CARPENTER.id,
        title = "Carpenter Door/Lock Repair",
        price = 199,
        mrp = 349,
        duration = "45 mins",
        bullets =
          listOf(
            "Fixes jammed wooden doors, mortise locks, latches & hinges",
            "Door alignment planing & screw reinforcement",
            "Also covers cupboard channels & aldrop alignment",
            "Clean sawdust sweep after completion",
          ),
        inclusions = listOf("Repair/alignment of 1 door, lock or cabinet hinge set"),
        exclusions = listOf("New lock body or handle hardware cost"),
        imageUrl = IMG_CARPENTER,
        fallbackKey = "ac",
      ),

      // ================= 8. HOME PAINTING =================
      ServiceItem(
        id = "hp_consult_touchup",
        categoryId = ServiceCategory.HOME_PAINTING.id,
        title = "Home Painting Consultation & Touch-up",
        price = 499,
        mrp = 799,
        duration = "60 – 90 mins",
        bullets =
          listOf(
            "On-site Noida wall inspection, dampness check & paint quote",
            "Includes minor putty & paint touch-up for nail holes/scuffs",
            "Asian Paints / Berger shade card guidance",
            "100% adjustable if full home painting is booked",
          ),
        inclusions =
          listOf(
            "Room-by-room measurement + detailed estimate",
            "Up to 15 sq ft minor patch touch-up (paint provided by customer)",
          ),
        exclusions = listOf("Full room painting or scaffolding"),
        imageUrl = IMG_PAINTING,
        fallbackKey = "hero",
      ),
    )
}
