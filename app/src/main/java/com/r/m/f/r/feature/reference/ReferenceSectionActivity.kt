package com.r.m.f.r.feature.reference

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.r.m.f.r.core.components.InvalidSectionRouteScreen
import com.r.m.f.r.core.practice.DataStorePracticeHistoryBackend
import com.r.m.f.r.core.practice.SectionProgressCalculator
import com.r.m.f.r.core.settings.SettingsRepository
import com.r.m.f.r.core.theme.FormulaRiaziTheme
import com.r.m.f.r.feature.home.HomeActivity
import com.r.m.f.r.feature.reference.absolutevalue.AbsoluteValueScreen
import com.r.m.f.r.feature.reference.algebra.AlgebraicCalculatorScreen
import com.r.m.f.r.feature.reference.classify.PrimeCheckScreen
import com.r.m.f.r.feature.reference.comparison.NumberComparisonScreen
import com.r.m.f.r.feature.reference.composite.CompositeNumbersScreen
import com.r.m.f.r.feature.reference.divisibility.DivisibilityRulesScreen
import com.r.m.f.r.feature.reference.divisors.DivisorsScreen
import com.r.m.f.r.feature.reference.expanded.ExpandedFormScreen
import com.r.m.f.r.feature.reference.factorization.PrimeFactorizationScreen
import com.r.m.f.r.feature.reference.gcdlcm.GcdLcmScreen
import com.r.m.f.r.feature.reference.geometry.GeometryFormulasScreen
import com.r.m.f.r.feature.reference.polygons.PolygonPropertiesScreen
import com.r.m.f.r.feature.reference.prime.PrimeNumbersScreen
import com.r.m.f.r.feature.reference.primegame.PrimeGameScreen
import com.r.m.f.r.feature.reference.scientific.ScientificNotationScreen
import com.r.m.f.r.feature.reference.units.MeasurementUnitsScreen

/**
 * Shared Compose host Activity for all 16 educational reference and calculator sections.
 */
class ReferenceSectionActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val referenceId = ReferenceSectionId.fromWireId(intent.getStringExtra(EXTRA_SECTION_ID))
        val settingsRepo = SettingsRepository.getInstance(this)
        val historyBackend = DataStorePracticeHistoryBackend.getInstance(this)

        setContent {
            val appSettings by settingsRepo.settings.collectAsStateWithLifecycle()
            LaunchedEffect(referenceId) {
                if (referenceId != null) {
                    settingsRepo.recordLastOpened(referenceId.sectionId.name, null)
                    historyBackend.recordToolUse(
                        SectionProgressCalculator.progressKeyFor(referenceId.sectionId)
                    )
                }
            }
            FormulaRiaziTheme(appSettings = appSettings) {
                if (referenceId == null) {
                    BackHandler { returnSafelyToHome() }
                    InvalidSectionRouteScreen(onReturnHome = ::returnSafelyToHome)
                } else {
                    when (referenceId) {
                        ReferenceSectionId.GEOMETRY_FORMULAS -> GeometryFormulasScreen(
                            onBackClick = { finish() }
                        )

                        ReferenceSectionId.DIVISIBILITY_RULES -> DivisibilityRulesScreen(
                            onBackClick = { finish() }
                        )

                        ReferenceSectionId.MEASUREMENT_UNITS -> MeasurementUnitsScreen(
                            onBackClick = { finish() }
                        )

                        ReferenceSectionId.ABSOLUTE_VALUE -> AbsoluteValueScreen(
                            onBackClick = { finish() }
                        )

                        ReferenceSectionId.COMPOSITE_NUMBERS -> CompositeNumbersScreen(
                            onBackClick = { finish() }
                        )

                        ReferenceSectionId.PRIME_NUMBERS -> PrimeNumbersScreen(
                            onBackClick = { finish() }
                        )

                        ReferenceSectionId.DIVISORS -> DivisorsScreen(
                            onBackClick = { finish() }
                        )

                        ReferenceSectionId.GCD_LCM -> GcdLcmScreen(
                            onBackClick = { finish() }
                        )

                        ReferenceSectionId.EXPANDED_FORM -> ExpandedFormScreen(
                            onBackClick = { finish() }
                        )

                        ReferenceSectionId.PRIME_CHECK -> PrimeCheckScreen(
                            onBackClick = { finish() }
                        )

                        ReferenceSectionId.POLYGON_PROPERTIES -> PolygonPropertiesScreen(
                            onBackClick = { finish() }
                        )

                        ReferenceSectionId.PRIME_FACTORIZATION -> PrimeFactorizationScreen(
                            onBackClick = { finish() }
                        )

                        ReferenceSectionId.NUMBER_COMPARISON -> NumberComparisonScreen(
                            onBackClick = { finish() }
                        )

                        ReferenceSectionId.PRIME_GAME -> PrimeGameScreen(
                            onBackClick = { finish() }
                        )

                        ReferenceSectionId.SCIENTIFIC_NOTATION -> ScientificNotationScreen(
                            onBackClick = { finish() }
                        )

                        ReferenceSectionId.ALGEBRAIC_CALCULATOR -> AlgebraicCalculatorScreen(
                            onBackClick = { finish() }
                        )
                    }
                }
            }
        }
    }

    private fun returnSafelyToHome() {
        if (isTaskRoot) {
            startActivity(Intent(this, HomeActivity::class.java))
        }
        finish()
    }

    companion object {
        const val EXTRA_SECTION_ID = "extra_reference_section_id"

        fun createIntent(context: Context, referenceSectionId: ReferenceSectionId): Intent =
            Intent(context, ReferenceSectionActivity::class.java).apply {
                putExtra(EXTRA_SECTION_ID, referenceSectionId.wireId)
            }
    }
}
