package com.example.reminder

data class Task(
    val title: String,
    val deadline: String,
    var isDone: Boolean = false
)