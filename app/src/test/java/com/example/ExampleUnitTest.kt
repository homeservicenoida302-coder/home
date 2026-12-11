package com.example

import com.example.data.DefaultServiceCatalog
import com.example.model.ServiceCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
  @Test
  fun `default catalog has exact service counts and rates`() {
    val services = DefaultServiceCatalog.services
    assertEquals(11, services.count { it.categoryId == ServiceCategory.KITCHEN_CLEANING.id })
    assertEquals(6, services.count { it.categoryId == ServiceCategory.BATHROOM_BALCONY.id })
    assertEquals(12, services.count { it.categoryId == ServiceCategory.SOFA_CARPET_MATTRESS.id })
    assertEquals(6, services.count { it.categoryId == ServiceCategory.PLUMBER.id })

    val combo = services.first { it.id == "kc_all_combo" }
    assertEquals(1500, combo.price)
    assertEquals(2500, combo.mrp)
    assertEquals(1000, combo.savings)

    val tapRepair = services.first { it.id == "pl_tap_repair" }
    assertEquals(49, tapRepair.price)
    assertEquals(149, tapRepair.mrp)

    assertTrue(services.all { it.price in 1..it.mrp })
  }
}
