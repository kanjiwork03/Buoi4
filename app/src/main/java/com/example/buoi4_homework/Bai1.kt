package com.example.buoi4_homework

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.ui.AppBarConfiguration
import com.example.buoi4_homework.databinding.ActivityBai1Binding
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import android.text.TextWatcher
import android.text.Editable
import android.app.DatePickerDialog
import java.util.Calendar
import java.text.SimpleDateFormat
import java.util.Locale




class Bai1 : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityBai1Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityBai1Binding.inflate(layoutInflater)
        setContentView(binding.root)
        // 1) Lấy view
        val dateEt = findViewById<EditText>(R.id.editTextDate)

// 2) Calendar mặc định (hôm nay)
        val cal = Calendar.getInstance()

// 3) Formatter kiểu dd/MM/yyyy (giống yêu cầu)
        val fmt = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

// 4) Khi bấm vào ô -> mở DatePickerDialog
        dateEt.setOnClickListener {
            val year  = cal.get(Calendar.YEAR)
            val month = cal.get(Calendar.MONTH)        // 0-11
            val day   = cal.get(Calendar.DAY_OF_MONTH)

            val dp = DatePickerDialog(
                this,
                { _, y, m, d ->
                    // cập nhật lại cal + set text cho ô nhập
                    cal.set(y, m, d)
                    dateEt.setText(fmt.format(cal.time))
                },
                year, month, day
            )

            // (khuyến nghị) Không cho chọn ngày tương lai
            dp.datePicker.maxDate = System.currentTimeMillis()

            dp.show()
        }

        val phoneInput = findViewById<EditText>(R.id.editTextPhone)
        val emailInput = findViewById<EditText>(R.id.editTextEmail)
        val button = findViewById<Button>(R.id.button)

        button.setOnClickListener {
            val phone = phoneInput.text.toString()
            val email = emailInput.text.toString()

            // Biến cờ hợp lệ
            var isValid = true

            // ✅ Kiểm tra số điện thoại (phải có 10 chữ số)
            if (!phone.matches(Regex("^[0-9]{10}$"))) {
                phoneInput.error = "Số điện thoại không hợp lệ (phải có 10 số)"
                isValid = false
            }

            // ✅ Kiểm tra email (pattern chuẩn)
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                emailInput.error = "Email không hợp lệ"
                isValid = false
            }

            // ✅ Nếu tất cả hợp lệ
            if (isValid) {
                Toast.makeText(this, "Cập nhật thành công!", Toast.LENGTH_SHORT).show()
            }
            val fullNameInput = findViewById<EditText>(R.id.fullName)
            val dateInput = findViewById<EditText>(R.id.editTextDate)
            val phoneInput = findViewById<EditText>(R.id.editTextPhone)
            val emailInput = findViewById<EditText>(R.id.editTextEmail)
            val cmtInput = findViewById<EditText>(R.id.editTextCMT)
            val button = findViewById<Button>(R.id.button)

// Ban đầu nút bị disable
            button.isEnabled = false

            // Hàm kiểm tra xem tất cả đã nhập chưa
            fun checkAllFields() {
                val allFilled = fullNameInput.text.isNotEmpty() &&
                        dateInput.text.isNotEmpty() &&
                        phoneInput.text.isNotEmpty() &&
                        emailInput.text.isNotEmpty() &&
                        cmtInput.text.isNotEmpty()

                button.isEnabled = allFilled
                button.alpha = if (button.isEnabled) 1.0f else 0.5f

            }

// Gắn TextWatcher để mỗi lần người dùng gõ thì kiểm tra lại
            val watcher = object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    checkAllFields()
                }
                override fun afterTextChanged(s: Editable?) {}
            }

// Áp dụng cho các ô nhập
            fullNameInput.addTextChangedListener(watcher)
            dateInput.addTextChangedListener(watcher)
            phoneInput.addTextChangedListener(watcher)
            emailInput.addTextChangedListener(watcher)
            cmtInput.addTextChangedListener(watcher)

        }



    }

}