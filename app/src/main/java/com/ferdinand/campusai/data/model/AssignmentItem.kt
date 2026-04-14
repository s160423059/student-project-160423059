package com.ferdinand.campusai.data.model

data class AssignmentItem(
    val id: String = "",
    val userId: String = "",
    val title: String = "",
    val courseName: String = "",
    val description: String = "",
    val deadline: Long = 0L,
    val status: String = "belum_mulai",
    val priority: String = "medium"
)