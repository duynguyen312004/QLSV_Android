package com.example.qlsv

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add)

        val etMSSV = findViewById<EditText>(R.id.etMSSV)
        val etName = findViewById<EditText>(R.id.etName)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etAddress = findViewById<EditText>(R.id.etAddress)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            val mssv = etMSSV.text.toString()
            val name = etName.text.toString()
            val phone = etPhone.text.toString()
            val address = etAddress.text.toString()

            if (mssv.isEmpty() || name.isEmpty()) {
                Toast.makeText(this, "Nhập đủ MSSV và Tên", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Tạo đối tượng Student mới
            val newStudent = Student(name, mssv, phone, address)

            // Trả dữ liệu về MainActivity
            val resultIntent = Intent()
            resultIntent.putExtra("NEW_STUDENT", newStudent)
            setResult(RESULT_OK, resultIntent)
            finish() // Đóng Activity này lại
        }
    }
}