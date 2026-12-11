package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.DefaultServiceCatalog
import com.example.model.ServiceCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `app name matches Home Service`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Home Service", appName)
  }

  @Test
  fun `default catalog has exact service divisions and rates`() {
    val services = DefaultServiceCatalog.services
    assertEquals(
      11,
      services.count { it.categoryId == ServiceCategory.KITCHEN_CLEANING.id },
    )
    assertEquals(
      6,
      services.count { it.categoryId == ServiceCategory.BATHROOM_BALCONY.id },
    )
    assertEquals(
      12,
      services.count { it.categoryId == ServiceCategory.SOFA_CARPET_MATTRESS.id },
    )
    assertEquals(
      6,
      services.count { it.categoryId == ServiceCategory.PLUMBER.id },
    )
    val fullKitchen = services.first { it.id == "kc_all_combo" }
    assertEquals(1500, fullKitchen.price)
    assertEquals(2500, fullKitchen.mrp)
    assertTrue(services.all { it.price <= it.mrp })
  }
}
