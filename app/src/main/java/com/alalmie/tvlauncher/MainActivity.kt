package com.alalmie.tvlauncher

import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.KeyEvent
import android.view.View
import android.widget.GridLayout
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private val screenBackground = Color.rgb(9, 11, 16)
    private val gold = Color.rgb(214, 173, 85)
    private val card = Color.rgb(24, 28, 38)
    private lateinit var appGrid: GridLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_FULLSCREEN or
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        buildScreen()
    }

    override fun onResume() {
        super.onResume()
        if (::appGrid.isInitialized) loadApps()
    }

    private fun buildScreen() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(34), dp(24), dp(34), dp(18))
            setBackgroundColor(screenBackground)
        }

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        val brand = TextView(this).apply {
            text = "ALALMIE"
            textSize = 25f
            setTextColor(gold)
            typeface = Typeface.create("sans-serif", Typeface.BOLD)
            letterSpacing = 0.16f
        }
        header.addView(brand)

        val subtitle = TextView(this).apply {
            text = "   TV LAUNCHER"
            textSize = 12f
            setTextColor(Color.LTGRAY)
            letterSpacing = 0.12f
        }
        header.addView(subtitle)
        root.addView(header)

        val title = TextView(this).apply {
            text = "تطبيقاتك"
            textSize = 21f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(0, dp(24), 0, dp(14))
        }
        root.addView(title)

        appGrid = GridLayout(this).apply {
            columnCount = 5
            rowCount = GridLayout.UNDEFINED
            useDefaultMargins = false
            alignmentMode = GridLayout.ALIGN_MARGINS
        }
        root.addView(appGrid, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
        ))

        val footer = TextView(this).apply {
            text = "ALALMIE  •  SMART TV"
            textSize = 10f
            setTextColor(Color.GRAY)
            gravity = Gravity.END or Gravity.CENTER_VERTICAL
            setPadding(0, dp(8), 0, 0)
        }
        root.addView(footer)
        setContentView(root)
        loadApps()
    }

    @Suppress("DEPRECATION")
    private fun loadApps() {
        appGrid.removeAllViews()
        val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LEANBACK_LAUNCHER)
        val pm = packageManager
        val apps = pm.queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)
            .filter { it.activityInfo.packageName != packageName }
            .sortedBy { it.loadLabel(pm).toString().lowercase() }

        val entries = if (apps.isNotEmpty()) apps else pm.queryIntentActivities(
            Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER),
            PackageManager.MATCH_DEFAULT_ONLY
        ).filter { it.activityInfo.packageName != packageName }
            .distinctBy { it.activityInfo.packageName }
            .sortedBy { it.loadLabel(pm).toString().lowercase() }

        entries.forEach { info ->
            val label = info.loadLabel(pm).toString()
            val item = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                background = rounded(card, dp(14))
                isFocusable = true
                isFocusableInTouchMode = true
                setPadding(dp(8), dp(12), dp(8), dp(12))
                foreground = selectableBackground()
                setOnClickListener {
                    val launch = pm.getLaunchIntentForPackage(info.activityInfo.packageName)
                    if (launch != null) startActivity(launch)
                }
                setOnFocusChangeListener { view, focused ->
                    view.background = rounded(
                        if (focused) Color.rgb(48, 42, 29) else card,
                        dp(14),
                        if (focused) gold else Color.rgb(45, 50, 62)
                    )
                    view.scaleX = if (focused) 1.04f else 1f
                    view.scaleY = if (focused) 1.04f else 1f
                }
            }

            val icon = TextView(this).apply {
                text = try {
                    info.loadIcon(pm).let { "●" }
                } catch (_: Exception) { "●" }
                textSize = 28f
                setTextColor(gold)
                gravity = Gravity.CENTER
            }
            item.addView(icon)

            val name = TextView(this).apply {
                text = label
                textSize = 12f
                setTextColor(Color.WHITE)
                gravity = Gravity.CENTER
                maxLines = 2
                ellipsize = android.text.TextUtils.TruncateAt.END
                setPadding(0, dp(8), 0, 0)
            }
            item.addView(name)

            val params = GridLayout.LayoutParams().apply {
                width = 0
                height = dp(112)
                columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                setMargins(dp(6), dp(6), dp(6), dp(6))
            }
            appGrid.addView(item, params)
        }

        if (entries.isEmpty()) {
            val empty = TextView(this).apply {
                text = "مفيش تطبيقات متاحة"
                textSize = 16f
                setTextColor(Color.LTGRAY)
            }
            appGrid.addView(empty)
        } else if (appGrid.childCount > 0) {
            appGrid.getChildAt(0).requestFocus()
        }
    }

    private fun rounded(color: Int, radius: Int, stroke: Int = Color.TRANSPARENT) =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.toFloat()
            if (stroke != Color.TRANSPARENT) setStroke(dp(2), stroke)
        }

    private fun selectableBackground(): android.graphics.drawable.Drawable? =
        try {
            val out = android.util.TypedValue()
            theme.resolveAttribute(android.R.attr.selectableItemBackground, out, true)
            getDrawable(out.resourceId)
        } catch (_: Exception) { null }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()
}
