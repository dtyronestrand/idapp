package com.jetbrains.instructionaldesignpro

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jetbrains.instructionaldesignpro.screens.ProjectListScreen
import com.jetbrains.instructionaldesignpro.screens.ProjectDetailsScreen
import com.jetbrains.instructionaldesignpro.data.Project
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

@Serializable
object ProjectList

@Serializable
data class ProjectDetails(val project: Project)

@Composable
fun App() {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme()
    ) {
        Surface {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = ProjectList) {
                composable<ProjectList> {
                    ProjectListScreen(onProjectClick = { project ->
                        navController.navigate(ProjectDetails(project))
                    })
                }
                composable<ProjectDetails> { backStackEntry ->
                    val projectDetails: ProjectDetails = backStackEntry.toRoute()
                    ProjectDetailsScreen(project = projectDetails.project)
                }
            }
        }
    }
}
