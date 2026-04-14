package com.ferdinand.campusai.ui.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ferdinand.campusai.data.model.ScheduleItem
import com.ferdinand.campusai.data.repository.AuthRepository
import com.ferdinand.campusai.data.repository.ScheduleRepository
import kotlinx.coroutines.launch
import java.util.Calendar

@Composable
fun DashboardScreen(
    onGoToSchedule: () -> Unit,
    onLogout: () -> Unit,
    authRepository: AuthRepository = AuthRepository(),
    scheduleRepository: ScheduleRepository = ScheduleRepository()
) {
    val todaySchedules = remember { mutableStateListOf<ScheduleItem>() }
    var errorText by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    fun getTodayName(): String {
        return when (Calendar.getInstance().get(Calendar.DAY_OF_WEEK)) {
            Calendar.MONDAY -> "Senin"
            Calendar.TUESDAY -> "Selasa"
            Calendar.WEDNESDAY -> "Rabu"
            Calendar.THURSDAY -> "Kamis"
            Calendar.FRIDAY -> "Jumat"
            Calendar.SATURDAY -> "Sabtu"
            Calendar.SUNDAY -> "Minggu"
            else -> ""
        }
    }

    fun loadTodaySchedules() {
        scope.launch {
            val result = scheduleRepository.getSchedules()
            result.onSuccess { allSchedules ->
                val todayName = getTodayName()
                todaySchedules.clear()
                todaySchedules.addAll(
                    allSchedules.filter { it.day.trim().equals(todayName, ignoreCase = true) }
                )
                errorText = ""
            }.onFailure {
                errorText = it.message ?: "Gagal memuat jadwal hari ini"
            }
        }
    }

    LaunchedEffect(Unit) {
        loadTodaySchedules()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Dashboard",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onGoToSchedule,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Buka Jadwal Kuliah")
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(
            onClick = {
                authRepository.logout()
                onLogout()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Logout")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Jadwal Hari Ini",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                if (errorText.isNotEmpty()) {
                    Text(
                        text = errorText,
                        color = MaterialTheme.colorScheme.error
                    )
                } else if (todaySchedules.isEmpty()) {
                    Text("Belum ada jadwal untuk hari ini")
                } else {
                    LazyColumn {
                        items(todaySchedules) { item ->
                            Column(modifier = Modifier.padding(bottom = 8.dp)) {
                                Text(
                                    text = item.courseName,
                                    style = MaterialTheme.typography.titleSmall
                                )
                                Text("${item.startTime} - ${item.endTime}")
                                Text("Ruang: ${item.room}")
                                Text("Dosen: ${item.lecturer}")
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Deadline Terdekat", style = MaterialTheme.typography.titleMedium)
                Text("Belum ada tugas")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Project Ongoing", style = MaterialTheme.typography.titleMedium)
                Text("Belum ada project")
            }
        }
    }
}