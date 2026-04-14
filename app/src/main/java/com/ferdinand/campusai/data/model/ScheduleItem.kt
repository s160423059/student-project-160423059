package com.ferdinand.campusai.data.model

data class ScheduleItem(
    val id: String = "",
    val userId: String = "",
    val courseName: String = "",
    val day: String = "",
    val startTime: String = "",
    val endTime: String = "",
    val room: String = "",
    val lecturer: String = "",
    val note: String = ""
)