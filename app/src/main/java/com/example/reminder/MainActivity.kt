package com.example.reminder

import android.content.Intent
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: TaskAdapter
    private lateinit var pref: PreferenceHelper
    private val taskList = mutableListOf<Task>()

    private val addTaskLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                val data = result.data
                val title = data?.getStringExtra("title")
                val deadline = data?.getStringExtra("deadline")

                if (!title.isNullOrEmpty() && !deadline.isNullOrEmpty()) {

                    // ✅ WAJIB isi isDone
                    val task = Task(title, deadline, false)

                    taskList.add(task)
                    pref.saveTasks(taskList)

                    // ✅ Lebih aman & smooth
                    adapter.notifyItemInserted(taskList.size - 1)
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvTasks = findViewById<RecyclerView>(R.id.rvTasks)
        val fabAdd = findViewById<FloatingActionButton>(R.id.fabAdd)

        pref = PreferenceHelper(this)

        // ✅ Load data tersimpan
        taskList.clear()
        taskList.addAll(pref.getTasks())

        adapter = TaskAdapter(taskList) {
            pref.saveTasks(taskList)
        }

        rvTasks.layoutManager = LinearLayoutManager(this)
        rvTasks.adapter = adapter

        fabAdd.setOnClickListener {
            val intent = Intent(this, AddEditTaskActivity::class.java)
            addTaskLauncher.launch(intent)
            overridePendingTransition(
                R.anim.slide_in_right,
                R.anim.slide_out_left
            )
        }
    }
}