package com.example.s72515_lab2_task2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import android.widget.ArrayAdapter
import android.widget.SeekBar
import android.widget.Toast
import com.example.s72515_lab2_task2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // --- Exposed Dropdown Setup ---
        val interests = resources.getStringArray(R.array.interests)
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, interests)
        binding.actInterest.setAdapter(adapter)

        // --- Email Validation ---
        binding.edtEmail.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun afterTextChanged(s: Editable?) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val email = s.toString().trim()
                binding.tilEmail.error = if (email.isNotEmpty() && !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    "Invalid email format"
                } else null
            }
        })

        // --- Password Validation ---
        binding.edtPassword.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun afterTextChanged(s: Editable?) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val pass = s.toString().trim()
                binding.tilPassword.error = if (pass.length < 6) {
                    "Password too short"
                } else null
            }
        })

        // --- SeekBar preview text size ---
        binding.seekTextSize.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onStartTrackingTouch(sb: SeekBar?) {}
            override fun onStopTrackingTouch(sb: SeekBar?) {}

            override fun onProgressChanged(sb: SeekBar?, value: Int, fromUser: Boolean) {
                val size = if (value < 10) 10f else value.toFloat()
                binding.tvPreview.textSize = size
            }
        })

        // --- Button click validation ---
        binding.btnCreate.setOnClickListener {
            val email = binding.edtEmail.text?.toString()?.trim().orEmpty()
            val pass = binding.edtPassword.text?.toString()?.trim().orEmpty()
            val interest = binding.actInterest.text?.toString()?.trim().orEmpty()
            val newsletter = if (binding.switchNewsletter.isChecked) "Yes" else "No"

            val emailOk = email.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
            val passOk = pass.length >= 6
            val interestOk = interest.isNotEmpty()

            if (!emailOk) binding.tilEmail.error = "Invalid email format"
            if (!passOk) binding.tilPassword.error = "Password too short"
            if (!interestOk) binding.tilInterest.error = "Please select an interest"

            if (emailOk && passOk && interestOk) {
                binding.tvResult.text = buildString {
                    append("✅ Account Created\n")
                    append("Email: $email\n")
                    append("Interest: $interest\n")
                    append("Newsletter: $newsletter\n")
                    append("Text Size: ${binding.seekTextSize.progress}")
                }
                Toast.makeText(this, "Welcome!", Toast.LENGTH_SHORT).show()
            } else {
                binding.tvResult.text = ""
            }
        }
    }
}

