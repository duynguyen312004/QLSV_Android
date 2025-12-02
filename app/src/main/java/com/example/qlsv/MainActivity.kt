package com.example.qlsv

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var studentAdapter: StudentAdapter
    private val studentList = mutableListOf<Student>()

    // Biến tạm để nhớ vị trí sinh viên đang được sửa
    private var selectedPosition: Int = -1

    // 1. Launcher xử lý khi THÊM mới xong
    private val addStudentLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val newStudent = result.data?.getSerializableExtra("NEW_STUDENT") as? Student
            if (newStudent != null) {
                studentList.add(newStudent)
                studentAdapter.notifyDataSetChanged()
                Toast.makeText(this, "Đã thêm: ${newStudent.name}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // 2. Launcher xử lý khi SỬA xong
    private val updateStudentLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val updatedStudent = result.data?.getSerializableExtra("UPDATED_STUDENT") as? Student
            if (updatedStudent != null && selectedPosition != -1) {
                studentList[selectedPosition] = updatedStudent
                studentAdapter.notifyDataSetChanged()
                Toast.makeText(this, "Đã cập nhật: ${updatedStudent.name}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)

        // Dữ liệu mẫu (Thêm trường phone và address rỗng)
        studentList.add(Student("Nguyễn Văn A", "20200001", "090123", "Hà Nội"))
        studentList.add(Student("Trần Thị B", "20200002", "090456", "Đà Nẵng"))

        studentAdapter = StudentAdapter(
            studentList,
            onEditClick = { student ->
                // Khi click vào item: Mở DetailActivity
                selectedPosition = studentList.indexOf(student) // Lưu lại vị trí để tí còn update
                val intent = Intent(this, DetailActivity::class.java)
                intent.putExtra("STUDENT_DATA", student)
                updateStudentLauncher.launch(intent)
            },
            onDeleteClick = { student ->
                studentList.remove(student)
                studentAdapter.notifyDataSetChanged()
                Toast.makeText(this, "Đã xóa ${student.name}", Toast.LENGTH_SHORT).show()
            }
        )

        recyclerView.adapter = studentAdapter
        recyclerView.layoutManager = LinearLayoutManager(this)
    }

    // 3. Khởi tạo Menu
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.option_menu, menu)
        return true
    }

    // 4. Bắt sự kiện click Menu Add
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_add -> {
                val intent = Intent(this, AddActivity::class.java)
                addStudentLauncher.launch(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}