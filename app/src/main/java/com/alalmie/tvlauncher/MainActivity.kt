package com.alalmie.tvlauncher

import android.app.Activity
import android.content.Intent
import android.content.pm.ResolveInfo
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.HorizontalScrollView
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private val bg = Color.rgb(13, 15, 20)
    private val surface = Color.rgb(30, 33, 40)
    private val muted = Color.rgb(172, 177, 187)
    private val white = Color.WHITE
    private val blue = Color.rgb(66, 133, 244)
    private lateinit var appsRow: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_FULLSCREEN or
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        buildHome()
    }

    override fun onResume() {
        super.onResume()
        if (::appsRow.isInitialized) loadApps()
    }

    private fun buildHome() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(dp(42), dp(22), dp(42), dp(18))
        }

        val top = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        top.addView(TextView(this).apply {
            text = "Google TV"
            textSize = 25f
            setTextColor(white)
            typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
        })
        val nav = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(42), 0, 0, 0)
        }
        listOf("الرئيسية", "التطبيقات", "المكتبة").forEachIndexed { index, label ->
            nav.addView(TextView(this).apply {
                text = label
                textSize = 15f
                setTextColor(if (index == 0) white else muted)
                typeface = if (index == 0) Typeface.DEFAULT_BOLD else Typeface.DEFAULT
                setPadding(dp(17), dp(12), dp(17), dp(12))
                isFocusable = true
                background = if (index == 0) pill(Color.rgb(48, 53, 64)) else null
                setOnClickListener {
                    if (label == "التطبيقات") appsRow.requestFocus()
                }
            })
        }
        top.addView(nav, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        top.addView(TextView(this).apply {
            text = "⌕"
            textSize = 31f
            setTextColor(white)
            gravity = Gravity.CENTER
            isFocusable = true
            setPadding(dp(12), 0, dp(12), 0)
        })
        top.addView(TextView(this).apply {
            text = "●"
            textSize = 22f
            setTextColor(Color.rgb(105, 190, 130))
            gravity = Gravity.CENTER
            setPadding(dp(12), 0, 0, 0)
        })
        root.addView(top)

        val content = ScrollView(this).apply {
            isFillViewport = true
            overScrollMode = View.OVER_SCROLL_NEVER
        }
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, dp(18), 0, dp(22))
        }

        val hero = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.BOTTOM
            setPadding(dp(34), dp(28), dp(34), dp(28))
            background = GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                intArrayOf(Color.rgb(37, 54, 78), Color.rgb(25, 29, 39), Color.rgb(67, 47, 38))
            ).apply { cornerRadius = dp(22).toFloat() }
            minimumHeight = dp(230)
        }
        hero.addView(TextView(this).apply {
            text = "ALALMIE TV"
            textSize = 12f
            letterSpacing = 0.18f
            setTextColor(Color.rgb(180, 205, 245))
        })
        hero.addView(TextView(this).apply {
            text = "كل الترفيه في مكان واحد"
            textSize = 29f
            setTextColor(white)
            typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
            setPadding(0, dp(7), 0, dp(5))
        })
        hero.addView(TextView(this).apply {
            text = "افتح تطبيقاتك المفضلة واستمتع بالمشاهدة على شاشتك."
            textSize = 14f
            setTextColor(Color.rgb(220, 224, 232))
        })
        val actions = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, dp(17), 0, 0)
        }
        actions.addView(TextView(this).apply {
            text = "  ▶  استكشف التطبيقات  "
            textSize = 14f
            setTextColor(white)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            background = pill(blue)
            setPadding(dp(17), dp(11), dp(17), dp(11))
            isFocusable = true
            setOnClickListener { appsRow.requestFocus() }
        })
        hero.addView(actions)
        page.addView(hero, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, dp(250)
        ))

        page.addView(sectionTitle("تطبيقاتك"))
        appsRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        val appsScroll = HorizontalScrollView(this).apply {
            isHorizontalScrollBarEnabled = false
            overScrollMode = View.OVER_SCROLL_NEVER
            addView(appsRow)
        }
        page.addView(appsScroll, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, dp(155)
        ))

        page.addView(sectionTitle("اكتشف المزيد"))
        val suggestions = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }
        listOf(
            Pair("مشاهدة الفيديو", Color.rgb(55, 76, 112)),
            Pair("الموسيقى", Color.rgb(86, 57, 91)),
            Pair("الألعاب", Color.rgb(48, 91, 77))
        ).forEach { item ->
            suggestions.addView(TextView(this).apply {
                text = item.first
                textSize = 17f
                setTextColor(white)
                gravity = Gravity.CENTER
                background = rounded(item.second, dp(16))
                isFocusable = true
            }, LinearLayout.LayoutParams(0, dp(105), 1f).apply {
                setMargins(dp(5), 0, dp(5), 0)
            })
        }
        page.addView(suggestions)
        content.addView(page)
        root.addView(content, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
        ))

        root.addView(TextView(this).apply {
            text = "ALALMIE  •  SMART TV"
            textSize = 10f
            setTextColor(Color.GRAY)
            gravity = Gravity.END
            setPadding(0, dp(8), 0, 0)
        })
        setContentView(root)
        loadApps()
    }

    @Suppress("DEPRECATION")
    private fun loadApps() {
        appsRow.removeAllViews()
        val pm = packageManager
        // Combine Android TV apps and regular Android launcher apps.
        // Do not prefer Leanback results exclusively: that hides phone-style apps.
        val tvIntent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LEANBACK_LAUNCHER)
        val mobileIntent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
        val tvApps = pm.queryIntentActivities(tvIntent, 0)
        val mobileApps = pm.queryIntentActivities(mobileIntent, 0)
        val unique = (tvApps + mobileApps)
            .filter { it.activityInfo.packageName != packageName }
            .distinctBy { it.activityInfo.packageName }
            .sortedBy { it.loadLabel(pm).toString().lowercase() }

        unique.forEach { info -> addAppCard(info) }
        if (unique.isEmpty()) {
            appsRow.addView(TextView(this).apply {
                text = "لم يتم العثور على تطبيقات"
                textSize = 15f
                setTextColor(muted)
                gravity = Gravity.CENTER_VERTICAL
            })
        }
    }

    private fun addAppCard(info: ResolveInfo) {
        val pm = packageManager
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            background = rounded(surface, dp(16))
            isFocusable = true
            isFocusableInTouchMode = true
            setPadding(dp(12), dp(10), dp(12), dp(10))
            setOnClickListener {
                val launch = pm.getLaunchIntentForPackage(info.activityInfo.packageName)
                if (launch != null) startActivity(launch)
            }
            setOnFocusChangeListener { view, focused ->
                view.background = rounded(
                    if (focused) Color.rgb(53, 65, 84) else surface,
                    dp(16),
                    if (focused) Color.rgb(130, 180, 255) else Color.TRANSPARENT
                )
                view.scaleX = if (focused) 1.07f else 1f
                view.scaleY = if (focused) 1.07f else 1f
            }
        }
        val icon = ImageView(this).apply {
            try { setImageDrawable(info.loadIcon(pm)) } catch (_: Exception) {}
            scaleType = ImageView.ScaleType.FIT_CENTER
        }
        card.addView(icon, LinearLayout.LayoutParams(dp(54), dp(54)))
        card.addView(TextView(this).apply {
            text = info.loadLabel(pm).toString()
            textSize = 12f
            setTextColor(white)
            gravity = Gravity.CENTER
            maxLines = 1
            ellipsize = android.text.TextUtils.TruncateAt.END
            setPadding(0, dp(9), 0, 0)
        })
        appsRow.addView(card, LinearLayout.LayoutParams(dp(132), dp(132)).apply {
            setMargins(dp(5), dp(7), dp(9), dp(7))
        })
    }

    private fun sectionTitle(value: String) = TextView(this).apply {
        text = value
        textSize = 20f
        setTextColor(white)
        typeface = Typeface.DEFAULT_BOLD
        setPadding(dp(2), dp(22), 0, dp(10))
    }

    private fun rounded(color: Int, radius: Int, stroke: Int = Color.TRANSPARENT) =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.toFloat()
            if (stroke != Color.TRANSPARENT) setStroke(dp(2), stroke)
        }

    private fun pill(color: Int) = GradientDrawable().apply {
        setColor(color)
        cornerRadius = dp(30).toFloat()
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()
}
