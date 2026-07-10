package com.example.percentagesplit

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.percentagesplit.databinding.ActivityMainBinding
import com.example.percentagesplit.databinding.ItemPersonBinding
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.abs

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // Keeps a reference to every person row currently on screen
    private val personRows = mutableListOf<ItemPersonBinding>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAddPerson.setOnClickListener { addPersonRow() }
        binding.btnCalculate.setOnClickListener { calculate() }

        // Start with two rows so the app isn't empty on first launch
        addPersonRow()
        addPersonRow()
    }

    private fun addPersonRow() {
        val rowBinding = ItemPersonBinding.inflate(
            LayoutInflater.from(this), binding.personContainer, false
        )
        rowBinding.etName.hint = "Person ${personRows.size + 1}"

        rowBinding.btnRemove.setOnClickListener {
            binding.personContainer.removeView(rowBinding.root)
            personRows.remove(rowBinding)
            updateRemainingLabel()
        }

        rowBinding.etPercentage.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) = updateRemainingLabel()
        })

        personRows.add(rowBinding)
        binding.personContainer.addView(rowBinding.root)
        updateRemainingLabel()
    }

    private fun updateRemainingLabel() {
        val totalPct = personRows.sumOf { it.etPercentage.text.toString().toDoubleOrNull() ?: 0.0 }
        val remaining = 100.0 - totalPct
        binding.tvRemaining.text = if (remaining >= 0) {
            "Remaining: ${trimNum(remaining)}%"
        } else {
            "Over by: ${trimNum(-remaining)}%"
        }
    }

    private fun trimNum(value: Double): String {
        return if (value == value.toLong().toDouble()) {
            value.toLong().toString()
        } else {
            String.format(Locale.getDefault(), "%.2f", value)
        }
    }

    private fun calculate() {
        val total = binding.etTotalAmount.text.toString().toDoubleOrNull()
        if (total == null || total <= 0) {
            Toast.makeText(this, "Enter a valid total amount", Toast.LENGTH_SHORT).show()
            return
        }

        if (personRows.isEmpty()) {
            Toast.makeText(this, "Add at least one person", Toast.LENGTH_SHORT).show()
            return
        }

        var totalPct = 0.0
        val currencyFormat = NumberFormat.getCurrencyInstance(Locale.getDefault())

        for (row in personRows) {
            val pct = row.etPercentage.text.toString().toDoubleOrNull() ?: 0.0
            totalPct += pct
            val amount = total * pct / 100.0
            row.tvResult.text = currencyFormat.format(amount)
        }

        updateRemainingLabel()

        // Warn (but don't block) if percentages don't add up to 100
        if (abs(totalPct - 100.0) > 0.01) {
            Toast.makeText(
                this,
                "Note: percentages add up to ${trimNum(totalPct)}%, not 100%",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
