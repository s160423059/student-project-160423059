package com.ferdinand.campusai.data.model

data class AttendanceItem(
    val id: String = "",
    val userId: String = "",
    val courseName: String = "",
    val date: String = "",
    val status: String = "hadir",
    val note: String = ""
)