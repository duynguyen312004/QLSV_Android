package com.example.qlsv

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var etMSSV: EditText
    private lateinit var etName: EditText
    private lateinit var btnAdd: Button
    private lateinit var btnUpdate: Button
    private lateinit var recyclerView: RecyclerView

    private lateinit var studentAdapter: StudentAdapter
    private val studentList = mutableListOf<Student>()

    //Bien de luu sinh vien dang duoc chon de sua
    private var currentEditingStudent: Student? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        // 1. Ánh xạ View
        etMSSV = findViewById(R.id.etMSSV)
        etName = findViewById(R.id.etName)
        btnAdd = findViewById(R.id.btnAdd)
        btnUpdate = findViewById(R.id.btnUpdate)
        recyclerView = findViewById(R.id.recyclerView)
        // 2. Setup dữ liệu mẫu (giống trong ảnh)
        studentList.add(Student("Nguyễn Văn A", "20200001"))
        studentList.add(Student("Trần Thị B", "20200002"))
        studentList.add(Student("Lê Văn C", "20200003"))
        // 3. Setup Adapter và RecyclerView
        studentAdapter = StudentAdapter(
            studentList,
            onEditClick = { student ->
                // Khi click vào item: Đẩy dữ liệu lên EditText
                etMSSV.setText(student.mssv)
                etName.setText(student.name)
                etMSSV.isEnabled = false // Thường update thì không sửa ID, hoặc tùy bạn
                currentEditingStudent = student // Lưu lại sinh viên đang chọn
            },
            onDeleteClick = { student ->
                // Khi click xóa
                studentList.remove(student)
                studentAdapter.notifyDataSetChanged()

                // Nếu xóa đúng thằng đang chọn để sửa thì clear ô nhập
                if (currentEditingStudent == student) {
                    clearInput()
                }
                Toast.makeText(this, "Đã xóa ${student.name}", Toast.LENGTH_SHORT).show()
            }
        )
        recyclerView.adapter = studentAdapter
        recyclerView.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(this)
        //4. Xu ly nut Add
        btnAdd.setOnClickListener {
            val mssv = etMSSV.text.toString()
            val name = etName.text.toString()
            if (mssv.isNotEmpty() && name.isNotEmpty()) {
                // Kiểm tra trùng MSSV
                val exists = studentList.any { it.mssv == mssv }
                if(!exists){
                    val newStudent = Student(name, mssv)
                    studentList.add(newStudent)
                    studentAdapter.notifyDataSetChanged()
                    clearInput()
                    Toast.makeText(this, "Đã thêm mới sinh viên", Toast.LENGTH_SHORT).show()
                }else{
                    Toast.makeText(this, "MSSV đã tồn tại", Toast.LENGTH_SHORT).show()
                }
            }else{
                Toast.makeText(this, "Vui lòng nhập đủ thông tin", Toast.LENGTH_SHORT).show()
            }
        }
        //5. Xu ly nut update
        btnUpdate.setOnClickListener { val name = etName.text.toString()

            if (currentEditingStudent != null && name.isNotEmpty()) {
                // Cập nhật tên cho sinh viên đang chọn
                currentEditingStudent?.name = name
                // (Nếu muốn cho sửa cả MSSV thì cập nhật ở đây, nhưng thường ID là khóa chính)

                studentAdapter.notifyDataSetChanged()
                clearInput()
                Toast.makeText(this, "Cập nhật thành công", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Vui lòng chọn sinh viên để sửa", Toast.LENGTH_SHORT).show()
            }
        }
    }
    // Hàm dọn dẹp ô nhập liệu
    private fun clearInput() {
        etMSSV.text.clear()
        etName.text.clear()
        etMSSV.isEnabled = true // Mở lại ô nhập MSSV cho trường hợp Add mới
        currentEditingStudent = null
        etMSSV.requestFocus()
    }
}