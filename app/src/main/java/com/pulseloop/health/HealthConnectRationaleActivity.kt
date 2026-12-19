package com.pulseloop.health

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.activity.ComponentActivity
import com.pulseloop.R

/**
 * Target of the "privacy policy" link in the Health Connect permission sheet — mandatory for
 * any app requesting health data types (official get-started guide). Pre-34 devices fire
 * `androidx.health.ACTION_SHOW_PERMISSIONS_RATIONALE` at this activity directly; API 34+
 * reaches the `ViewPermissionUsageActivity` alias (manifest, guarded by
 * START_VIEW_PERMISSION_USAGE), which targets this same screen.
 *
 * In-app rationale, no hosted URL — the Gadgetbridge precedent for sideload-only
 * distribution (docs/health-connect-integration.md §2, caveat 2).
 */
class HealthConnectRationaleActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val title = TextView(this).apply {
            text = getString(R.string.hc_rationale_title)
            textSize = 18f
            setPadding(0, 0, 0, dp(12))
        }
        val body = TextView(this).apply {
            text = getString(R.string.hc_rationale_body)

        }
        val column = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(24), dp(24), dp(24), dp(24))
            addView(title)
            addView(body)
        }
        setContentView(ScrollView(this).apply { addView(column) })
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
