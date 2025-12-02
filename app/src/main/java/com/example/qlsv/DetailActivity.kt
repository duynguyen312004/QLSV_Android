package com.example.qlsv

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add) // Tận dụng lại layout Add cho nhanh

        val etMSSV = findViewById<EditText>(R.id.etMSSV)
        val etName = findViewById<EditText>(R.id.etName)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etAddress = findViewById<EditText>(R.id.etAddress)
        val btnSave = findViewById<Button>(R.id.btnSave)
        btnSave.text = "Cập nhật" // Đổi tên nút

        // 1. Nhận dữ liệu từ MainActivity gửi sang
        val student = intent.getSerializableExtra("STUDENT_DATA") as? Student

        // 2. Hiển thị lên màn hình
        if (student != null) {
            etMSSV.setText(student.mssv)
            etName.setText(student.name)
            etPhone.setText(student.phone)
            etAddress.setText(student.address)
            etMSSV.isEnabled = false // Thường thì không cho sửa MSSV (Khóa chính)
        }

        // 3. Xử lý nút Cập nhật
        btnSave.setOnClickListener {
            val updatedName = etName.text.toString()
            val updatedPhone = etPhone.text.toString()
            val updatedAddress = etAddress.text.toString()

            // Cập nhật lại đối tượng (MSSV giữ nguyên)
            student?.name = updatedName
            student?.phone = updatedPhone
            student?.address = updatedAddress

            // Trả về MainActivity
            val resultIntent = Intent()
            resultIntent.putExtra("UPDATED_STUDENT", student)
            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }
}