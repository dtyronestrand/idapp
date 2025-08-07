package com.jetbrains.instructionaldesignpro.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.jetbrains.instructionaldesignpro.data.Project
import com.jetbrains.instructionaldesignpro.data.Task

@Composable
fun ProjectListScreen(onProjectClick: (Project) -> Unit) {
    val projects = listOf(
        Project(1, "Project 1", "Description 1", listOf(Task(1, "Task 1", "In Progress"))),
        Project(2, "Project 2", "Description 2", listOf(Task(2, "Task 2", "Completed"))),
        Project(3, "Project 3", "Description 3", listOf(Task(3, "Task 3", "To Do")))
    )

    LazyColumn {
        items(projects) { project ->
            Text(project.name, modifier = androidx.compose.ui.Modifier.clickable { onProjectClick(project) })
        }
    }
}
