package com.teils.common.loans.source

import android.content.Context
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.teils.common.loans.data.source.assets.loans.LoansAsset
import com.teils.common.loans.data.source.assets.loans.dto.LoansAssetDto
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LoansAssetInstrumentedTest {

    @Test
    fun testLoansJsonParsing() {
        // GIVEN
        val context: Context = InstrumentationRegistry.getInstrumentation().targetContext
        val loansAsset = LoansAsset(context)

        // WHEN
        val result = loansAsset.getLoans()
        val loans: List<LoansAssetDto>? = result.getOrNull()

        // THEN
        assertTrue(result.isSuccess)
        assertNotNull(loans)
        assertTrue(loans!!.isNotEmpty())

        loans.forEach { loan ->
            assertTrue(loan.type.isNotBlank())
            assertTrue(loan.nameKey.isNotBlank())
            assertTrue(loan.interestRate > 0)
            assertTrue(loan.paymentType.isNotBlank())
            assertTrue(loan.imageKey.isNotBlank())
            assertTrue(loan.colorHex.matches(Regex("^#([A-Fa-f0-9]{6})$")))

            loan.maximumAmountRub?.let {
                assertTrue(it.toLongOrNull() != null)
            }
            loan.maximumDurationYears?.let {
                assertTrue(it > 0)
            }

            val nameResId = context.resources.getIdentifier(
                loan.nameKey,
                "string",
                context.packageName,
            )
            assertTrue(nameResId != 0)

            val imageResId = context.resources.getIdentifier(
                loan.imageKey,
                "drawable",
                context.packageName,
            )
            assertTrue(imageResId != 0)
        }
    }
}