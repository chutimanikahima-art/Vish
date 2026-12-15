package com.hima.admin

import android.app.Activity
import android.app.AlertDialog
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.*
import org.json.JSONObject

class AdminActivity : Activity() {
    private val prefs by lazy { getSharedPreferences("hima_admin_draft", MODE_PRIVATE) }
    private var keyColor = Color.rgb(42, 43, 58)
    private var textColor = Color.WHITE
    private var boardColor = Color.rgb(20, 20, 31)
    private var keyRadius = 15
    private var keyHeight = 48
    private var fontSize = 16
    private var selectedPanel = "Keys"
    private lateinit var preview: LinearLayout
    private lateinit var status: TextView
    private lateinit var root: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        loadDraft()
        showHome()
    }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    private fun bg(color: Int, radius: Int = 18, stroke: Int = 0): GradientDrawable =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
            if (stroke != 0) setStroke(dp(1), stroke)
        }

    private fun text(value: String, size: Float, color: Int = Color.WHITE, bold: Boolean = false): TextView =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
        }

    private fun button(label: String, onClick: () -> Unit): TextView =
        TextView(this).apply {
            text = label
            textSize = 14f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(dp(14), dp(12), dp(14), dp(12))
            background = bg(Color.rgb(54, 48, 79), 14, Color.rgb(105, 85, 160))
            setOnClickListener { onClick() }
        }

    private fun base(title: String): LinearLayout {
        val outer = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(18))
            setBackgroundColor(Color.rgb(16, 16, 26))
        }
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        header.addView(text("HIMA", 24f, Color.rgb(205, 181, 255), true))
        val spacer = Space(this)
        header.addView(spacer, LinearLayout.LayoutParams(0, 1, 1f))
        header.addView(text("ADMIN STUDIO", 11f, Color.LTGRAY, true))
        outer.addView(header)
        outer.addView(text(title, 25f, Color.WHITE, true).apply {
            setPadding(0, dp(18), 0, dp(5))
        })
        outer.addView(text("Design your keyboard. Preview every change.", 13f, Color.LTGRAY))
        setContentView(ScrollView(this).apply { addView(outer) })
        root = outer
        return outer
    }

    private fun showHome() {
        val box = base("Creator Dashboard")
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(18), dp(16), dp(18))
            background = bg(Color.rgb(34, 30, 52), 20, Color.rgb(99, 75, 145))
        }
        card.addView(text("HIMA BOARD DESIGNER", 17f, Color.WHITE, true))
        card.addView(text("Create themes, customize keys and publish designs to your HIMA Board users.", 13f, Color.LTGRAY).apply {
            setPadding(0, dp(8), 0, dp(12))
        })
        card.addView(button("OPEN VISUAL + ADVANCED EDITOR") { showEditor() })
        box.addView(card, marginParams(top = 22))
        box.addView(text("WORKSPACE", 12f, Color.rgb(180, 165, 220), true).apply {
            setPadding(0, dp(24), 0, dp(10))
        })
        box.addView(button("＋  New keyboard design") { resetDesign(); showEditor() }, marginParams(bottom = 10))
        box.addView(button("▣  Open saved draft") { loadDraft(); showEditor() }, marginParams(bottom = 10))
        box.addView(button("◉  Team access") {
            AlertDialog.Builder(this)
                .setTitle("Team access")
                .setMessage("Team sign-in and role permissions will be enabled after Firebase project setup. Only approved team accounts will be able to publish.")
                .setPositiveButton("OK", null).show()
        }, marginParams(bottom = 10))
        box.addView(text("Cloud publishing is not connected yet. Draft editing works locally on this device.", 12f, Color.LTGRAY).apply {
            setPadding(0, dp(16), 0, 0)
        })
    }

    private fun showEditor() {
        val box = base("Keyboard Editor")
        box.addView(text("LIVE PREVIEW", 12f, Color.rgb(190, 175, 235), true).apply {
            setPadding(0, dp(18), 0, dp(8))
        })
        preview = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(9), dp(12), dp(9), dp(12))
            background = bg(boardColor, 20, Color.rgb(75, 70, 95))
        }
        box.addView(preview, marginParams(bottom = 14))
        renderPreview()

        val tabs = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        listOf("Keys", "Colors", "Layout", "Text").forEach { tab ->
            tabs.addView(button(tab) {
                selectedPanel = tab
                showEditor()
            }, LinearLayout.LayoutParams(0, dp(44), 1f).apply { setMargins(dp(2), 0, dp(2), 0) })
        }
        box.addView(tabs, marginParams(bottom = 12))
        when (selectedPanel) {
            "Keys" -> {
                section(box, "KEY STYLE")
                box.addView(text("Key corner radius: $keyRadius dp", 13f, Color.LTGRAY))
                addSlider(box, 4, 28, keyRadius) { keyRadius = it; showEditor() }
                box.addView(text("Key height: $keyHeight dp", 13f, Color.LTGRAY))
                addSlider(box, 36, 68, keyHeight) { keyHeight = it; showEditor() }
                box.addView(text("Key background", 13f, Color.LTGRAY).apply { setPadding(0, dp(8), 0, dp(5)) })
                addSwatches(box, keyPalette()) { keyColor = it; showEditor() }
            }
            "Colors" -> {
                section(box, "COLOR STUDIO")
                box.addView(text("Keyboard background", 13f, Color.LTGRAY))
                addSwatches(box, boardPalette()) { boardColor = it; showEditor() }
                box.addView(text("Key background", 13f, Color.LTGRAY).apply { setPadding(0, dp(14), 0, dp(5)) })
                addSwatches(box, keyPalette()) { keyColor = it; showEditor() }
                box.addView(text("Key text", 13f, Color.LTGRAY).apply { setPadding(0, dp(14), 0, dp(5)) })
                addSwatches(box, listOf(Color.WHITE, Color.BLACK, Color.YELLOW, Color.CYAN)) { textColor = it; showEditor() }
            }
            "Layout" -> {
                section(box, "LAYOUT STUDIO")
                box.addView(text("This first editor milestone previews a standard QWERTY layout. Custom key placement and drag-and-drop layout editing are planned for the next milestone.", 13f, Color.LTGRAY))
                box.addView(button("Reset layout preview") { resetDesign(); showEditor() }, marginParams(top = 12))
            }
            else -> {
                section(box, "TYPOGRAPHY")
                box.addView(text("Key label size: $fontSize sp", 13f, Color.LTGRAY))
                addSlider(box, 11, 23, fontSize) { fontSize = it; showEditor() }
                box.addView(text("Key label weight: Bold preview", 12f, Color.LTGRAY).apply { setPadding(0, dp(8), 0, 0) })
            }
        }

        val actions = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        actions.addView(button("SAVE DRAFT") { saveDraft(); toast("Draft saved on this device") },
            LinearLayout.LayoutParams(0, dp(48), 1f).apply { setMargins(0, dp(18), dp(5), 0) })
        actions.addView(button("PUBLISH") { publishInfo() },
            LinearLayout.LayoutParams(0, dp(48), 1f).apply { setMargins(dp(5), dp(18), 0, 0) })
        box.addView(actions)
        status = text("Draft status: local preview", 12f, Color.LTGRAY).apply { setPadding(0, dp(12), 0, 0) }
        box.addView(status)
        box.addView(button("← Dashboard") { showHome() }, marginParams(top = 14))
    }

    private fun renderPreview() {
        preview.removeAllViews()
        val row1 = listOf("Q","W","E","R","T","Y","U","I","O","P")
        val row2 = listOf("A","S","D","F","G","H","J","K","L")
        val row3 = listOf("⇧","Z","X","C","V","B","N","M","⌫")
        listOf(row1, row2, row3).forEach { letters ->
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER
            }
            letters.forEach { letter ->
                val key = TextView(this).apply {
                    text = letter
                    gravity = Gravity.CENTER
                    textSize = fontSize.toFloat()
                    setTextColor(textColor)
                    typeface = Typeface.DEFAULT_BOLD
                    background = bg(keyColor, keyRadius)
                    setOnClickListener { toast("Preview key: $letter") }
                }
                row.addView(key, LinearLayout.LayoutParams(0, dp(keyHeight), 1f).apply {
                    setMargins(dp(2), dp(3), dp(2), dp(3))
                })
            }
            preview.addView(row)
        }
        val bottom = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER }
        listOf("☺", "123", "English", "space", "↵").forEach { label ->
            val key = TextView(this).apply {
                text = label; gravity = Gravity.CENTER; textSize = 12f; setTextColor(textColor)
                background = bg(keyColor, keyRadius)
            }
            bottom.addView(key, LinearLayout.LayoutParams(0, dp(keyHeight), if (label == "space") 2.8f else 1f).apply {
                setMargins(dp(2), dp(3), dp(2), dp(3))
            })
        }
        preview.addView(bottom)
    }

    private fun section(parent: LinearLayout, label: String) {
        parent.addView(text(label, 12f, Color.rgb(190, 175, 235), true).apply {
            setPadding(0, dp(8), 0, dp(8))
        })
    }

    private fun addSlider(parent: LinearLayout, min: Int, max: Int, current: Int, changed: (Int) -> Unit) {
        val seek = SeekBar(this).apply {
            this.max = max - min
            progress = current - min
            progressTintList = android.content.res.ColorStateList.valueOf(Color.rgb(180, 145, 255))
            thumbTintList = android.content.res.ColorStateList.valueOf(Color.WHITE)
            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(s: SeekBar?, p: Int, user: Boolean) {
                    if (user) changed(p + min)
                }
                override fun onStartTrackingTouch(s: SeekBar?) {}
                override fun onStopTrackingTouch(s: SeekBar?) {}
            })
        }
        parent.addView(seek, marginParams(bottom = 8))
    }

    private fun addSwatches(parent: LinearLayout, colors: List<Int>, chosen: (Int) -> Unit) {
        val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        colors.forEach { color ->
            val swatch = View(this).apply {
                background = bg(color, 50, Color.WHITE)
                setOnClickListener { chosen(color) }
            }
            row.addView(swatch, LinearLayout.LayoutParams(dp(38), dp(38)).apply {
                setMargins(dp(4), dp(5), dp(4), dp(5))
            })
        }
        parent.addView(row)
    }

    private fun keyPalette() = listOf(
        Color.rgb(42,43,58), Color.rgb(78,64,112), Color.rgb(39,87,91),
        Color.rgb(115,62,92), Color.rgb(220,220,230), Color.BLACK
    )
    private fun boardPalette() = listOf(
        Color.rgb(20,20,31), Color.rgb(34,28,48), Color.rgb(245,240,250),
        Color.rgb(20,55,60), Color.rgb(65,32,50), Color.BLACK
    )

    private fun saveDraft() {
        val json = JSONObject().apply {
            put("keyColor", keyColor); put("textColor", textColor); put("boardColor", boardColor)
            put("keyRadius", keyRadius); put("keyHeight", keyHeight); put("fontSize", fontSize)
            put("schemaVersion", 1)
        }
        prefs.edit().putString("design_json", json.toString()).apply()
    }

    private fun loadDraft() {
        val raw = prefs.getString("design_json", null) ?: return
        try {
            val j = JSONObject(raw)
            keyColor = j.optInt("keyColor", keyColor)
            textColor = j.optInt("textColor", textColor)
            boardColor = j.optInt("boardColor", boardColor)
            keyRadius = j.optInt("keyRadius", keyRadius)
            keyHeight = j.optInt("keyHeight", keyHeight)
            fontSize = j.optInt("fontSize", fontSize)
        } catch (_: Exception) { }
    }

    private fun resetDesign() {
        keyColor = Color.rgb(42,43,58); textColor = Color.WHITE
        boardColor = Color.rgb(20,20,31); keyRadius = 15; keyHeight = 48; fontSize = 16
        selectedPanel = "Keys"
    }

    private fun publishInfo() {
        AlertDialog.Builder(this)
            .setTitle("Cloud publishing not connected")
            .setMessage("Your design can be saved as a local draft now. Firebase setup, team sign-in, secure publish permissions and keyboard auto-sync are the next development milestone.")
            .setPositiveButton("Save draft") { _, _ -> saveDraft(); toast("Draft saved") }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun marginParams(top: Int = 0, bottom: Int = 0) =
        LinearLayout.LayoutParams(-1, -2).apply { setMargins(0, dp(top), 0, dp(bottom)) }

    private fun toast(message: String) = Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}
