package com.ferdinand.campusai.data.model

data class ProjectItem(
    val id: String = "",
    val userId: String = "",
    val title: String = "",
    val courseName: String = "",
    val description: String = "",
    val members: List<String> = emptyList(),
    val deadline: Long = 0L,
    val progress: Int = 0,
    val status: String = "ongoing"
)