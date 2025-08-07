package com.jetbrains.instructionaldesignpro.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.jetbrains.instructionaldesignpro.data.Project

@Composable
fun ProjectDetailsScreen(project: Project) {
    Column {
        Text("Project: ${project.name}")
        Text("Description: ${project.description}")
        LazyColumn {
            items(project.tasks) { task ->
                Text("Task: ${task.name} - ${task.status}")
            }
        }
    }
}
