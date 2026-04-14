package com.ferdinand.campusai.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.ferdinand.campusai.data.model.ScheduleItem
import kotlinx.coroutines.tasks.await

class ScheduleRepository(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance(),
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    suspend fun addSchedule(
        courseName: String,
        day: String,
        startTime: String,
        endTime: String,
        room: String,
        lecturer: String,
        note: String
    ): Result<Unit> {
        return try {
            val uid = auth.currentUser?.uid ?: return Result.failure(Exception("User belum login"))
            val docRef = firestore.collection("schedules").document()

            val item = ScheduleItem(
                id = docRef.id,
                userId = uid,
                courseName = courseName,
                day = day,
                startTime = startTime,
                endTime = endTime,
                room = room,
                lecturer = lecturer,
                note = note
            )

            docRef.set(item).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getSchedules(): Result<List<ScheduleItem>> {
        return try {
            val uid = auth.currentUser?.uid ?: return Result.failure(Exception("User belum login"))

            val result = firestore.collection("schedules")
                .whereEqualTo("userId", uid)
                .get()
                .await()

            val data = result.documents.mapNotNull { it.toObject(ScheduleItem::class.java) }
            Result.success(data)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}