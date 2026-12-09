package de.yannick.thbwidget

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ImageView
import android.widget.Spinner
import android.widget.TextView
import java.text.NumberFormat
import java.util.Locale

/** Hintergrundseite: Baht-Betrag in Massagen und Kokosnüsse am gewählten Ort umrechnen. */
class UnitsActivity : Activity() {

    companion object {
        const val EXTRA_THB = "thb"
    }

    private var thb = 0.0
    private lateinit var massages: TextView
    private lateinit var massageNote: TextView
    private lateinit var coconuts: TextView
    private lateinit var coconutNote: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_units)
        setFinishOnTouchOutside(true)

        findViewById<ImageView>(R.id.title_art)
            .setImageBitmap(TitleArt.render(this, getString(R.string.app_name), 52f))

        thb = intent.getDoubleExtra(EXTRA_THB, 0.0)
        findViewById<TextView>(R.id.thb_amount).text = RateStore.formatThb(thb)

        massages = findViewById(R.id.massages)
        massageNote = findViewById(R.id.massage_note)
        coconuts = findViewById(R.id.coconuts)
        coconutNote = findViewById(R.id.coconut_note)

        val spinner = findViewById<Spinner>(R.id.location)
        val adapter = ArrayAdapter(
            this, R.layout.spinner_item, ThaiUnits.LOCATIONS.map { it.name }
        )
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item)
        spinner.adapter = adapter
        spinner.setSelection(RateStore.locationIndex(this).coerceIn(0, ThaiUnits.LOCATIONS.lastIndex))
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p: AdapterView<*>?, v: View?, pos: Int, id: Long) {
                RateStore.setLocationIndex(this@UnitsActivity, pos)
                update(ThaiUnits.LOCATIONS[pos])
            }
            override fun onNothingSelected(p: AdapterView<*>?) {}
        }

        findViewById<Button>(R.id.back).setOnClickListener { finish() }
    }

    private fun update(loc: ThaiLocation) {
        val m = thb / loc.massageThb
        val c = thb / loc.coconutThb
        massages.text = "${fmt(m)} ${if (isOne(m)) "Massage" else "Massagen"}"
        coconuts.text = "${fmt(c)} ${if (isOne(c)) "Kokosnuss" else "Kokosnüsse"}"
        massageNote.text = "1 Std. Thai-Massage ≈ ${loc.massageThb} ฿"
        coconutNote.text = "frische Kokosnuss ≈ ${loc.coconutThb} ฿"
    }

    private fun isOne(v: Double) = fmt(v) == "1"

    private fun fmt(v: Double): String =
        NumberFormat.getNumberInstance(Locale.GERMANY).apply {
            minimumFractionDigits = 0
            maximumFractionDigits = if (v < 100) 1 else 0
        }.format(v)
}
