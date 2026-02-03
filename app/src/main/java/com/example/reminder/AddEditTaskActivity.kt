package com.example.reminder

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import java.util.Calendar

class AddEditTaskActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_task)

        val etTask = findViewById<TextInputEditText>(R.id.etTask)
        val etDeadline = findViewById<TextInputEditText>(R.id.etDeadline)
        val btnSave = findViewById<Button>(R.id.btnSave)

        // 📅 Date Picker
        etDeadline.setOnClickListener {
            val cal = Calendar.getInstance()
            DatePickerDialog(
                this,
                { _, y, m, d ->
                    etDeadline.setText("$d/${m + 1}/$y")
                },
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        btnSave.setOnClickListener {
            val title = etTask.text?.toString()?.trim()
            val deadline = etDeadline.text?.toString()?.trim()

            if (title.isNullOrEmpty() || deadline.isNullOrEmpty()) {
                etTask.error = "Lengkapi data"
                return@setOnClickListener
            }

            // 🔁 KIRIM BALIK KE MAIN
            val intent = Intent()
            intent.putExtra("title", title)
            intent.putExtra("deadline", deadline)
            setResult(RESULT_OK, intent)
            finish()
        }
    }
}
