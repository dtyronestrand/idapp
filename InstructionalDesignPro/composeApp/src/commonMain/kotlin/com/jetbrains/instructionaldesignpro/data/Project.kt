package com.jetbrains.instructionaldesignpro.data

import kotlinx.serialization.Serializable

@Serializable
data class Project(
    val id: Int,
    val name: String,
    val description: String,
    val tasks: List<Task>
)

@Serializable
data class Task(
    val id: Int,
    val name: String,
    val status: String
)
