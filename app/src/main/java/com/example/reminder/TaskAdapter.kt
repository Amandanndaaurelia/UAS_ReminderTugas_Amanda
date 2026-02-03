package com.example.reminder

import android.app.AlertDialog
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class TaskAdapter(
    private val tasks: MutableList<Task>,
    private val onDelete: () -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    class TaskViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val cbDone: CheckBox = view.findViewById(R.id.cbDone)
        val tvDeadline: TextView = view.findViewById(R.id.tvDeadline)
        val container: LinearLayout = view.findViewById(R.id.taskContainer)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]

        holder.cbDone.text = task.title
        holder.tvDeadline.text = "Deadline: ${task.deadline}"
        holder.cbDone.isChecked = task.isDone

        // =====================
        // 🎨 WARNA BERDASARKAN DEADLINE
        // =====================
        val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val today = Calendar.getInstance().time
        val deadlineDate = sdf.parse(task.deadline)

        if (deadlineDate != null) {
            val diff = deadlineDate.time - today.time
            val days = diff / (1000 * 60 * 60 * 24)

            when {
                days <= 0 -> holder.container.setBackgroundColor(Color.parseColor("#FFCDD2")) // merah
                days <= 3 -> holder.container.setBackgroundColor(Color.parseColor("#FFF9C4")) // kuning
                else -> holder.container.setBackgroundColor(Color.parseColor("#C8E6C9")) // hijau
            }
        }

        // =====================
        // ✅ CHECKLIST + KONFIRMASI HAPUS
        // =====================
        holder.cbDone.setOnCheckedChangeListener(null)

        holder.cbDone.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                AlertDialog.Builder(holder.itemView.context)
                    .setTitle("Tugas selesai?")
                    .setMessage("Apakah tugas ini ingin dihapus dari daftar?")
                    .setPositiveButton("Ya") { _, _ ->
                        tasks.removeAt(position)
                        notifyItemRemoved(position)
                        onDelete()
                    }
                    .setNegativeButton("Tidak") { _, _ ->
                        holder.cbDone.isChecked = false
                    }
                    .show()
            }
        }
    }

    override fun getItemCount(): Int = tasks.size
}