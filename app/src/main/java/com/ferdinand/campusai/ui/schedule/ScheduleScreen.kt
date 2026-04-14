package com.ferdinand.campusai.ui.schedule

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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ferdinand.campusai.data.model.ScheduleItem
import com.ferdinand.campusai.data.repository.ScheduleRepository
import kotlinx.coroutines.launch

@Composable
fun ScheduleScreen(
    repository: ScheduleRepository = ScheduleRepository()
) {
    var courseName by remember { mutableStateOf("") }
    var day by remember { mutableStateOf("") }
    var startTime by remember { mutableStateOf("") }
    var endTime by remember { mutableStateOf("") }
    var room by remember { mutableStateOf("") }
    var lecturer by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var errorText by remember { mutableStateOf("") }
    var successText by remember { mutableStateOf("") }

    val schedules = remember { mutableStateListOf<ScheduleItem>() }
    val scope = rememberCoroutineScope()

    fun loadSchedules() {
        scope.launch {
            val result = repository.getSchedules()
            result.onSuccess {
                schedules.clear()
                schedules.addAll(it)
            }.onFailure {
                errorText = it.message ?: "Gagal memuat jadwal"
            }
        }
    }

    LaunchedEffect(Unit) {
        loadSchedules()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Jadwal Kuliah",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = courseName,
            onValueChange = { courseName = it },
            label = { Text("Nama Mata Kuliah") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = day,
            onValueChange = { day = it },
            label = { Text("Hari") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = startTime,
            onValueChange = { startTime = it },
            label = { Text("Jam Mulai") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = endTime,
            onValueChange = { endTime = it },
            label = { Text("Jam Selesai") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = room,
            onValueChange = { room = it },
            label = { Text("Ruang") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = lecturer,
            onValueChange = { lecturer = it },
            label = { Text("Dosen") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = note,
            onValueChange = { note = it },
            label = { Text("Catatan") },
            modifier = Modifier.fillMaxWidth()
        )

        if (errorText.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = errorText, color = MaterialTheme.colorScheme.error)
        }

        if (successText.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = successText)
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                scope.launch {
                    val result = repository.addSchedule(
                        courseName = courseName,
                        day = day,
                        startTime = startTime,
                        endTime = endTime,
                        room = room,
                        lecturer = lecturer,
                        note = note
                    )

                    result.onSuccess {
                        successText = "Jadwal berhasil ditambahkan"
                        errorText = ""
                        courseName = ""
                        day = ""
                        startTime = ""
                        endTime = ""
                        room = ""
                        lecturer = ""
                        note = ""
                        loadSchedules()
                    }.onFailure {
                        errorText = it.message ?: "Gagal menambah jadwal"
                        successText = ""
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tambah Jadwal")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(schedules) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(item.courseName, style = MaterialTheme.typography.titleMedium)
                        Text("${item.day} | ${item.startTime} - ${item.endTime}")
                        Text("Ruang: ${item.room}")
                        Text("Dosen: ${item.lecturer}")
                        if (item.note.isNotBlank()) {
                            Text("Catatan: ${item.note}")
                        }
                    }
                }
            }
        }
    }
}