package com.example.taskify.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.taskify.screens.PantallaAlarmas
import com.example.taskify.screens.PantallaCalendario
import com.example.taskify.screens.PantallaTareas

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(

        navController = navController,

        startDestination = "tareas",
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }

    ) {

        composable("tareas") {

            PantallaTareas(
                navController = navController
            )

        }

        composable("alarmas") {

            PantallaAlarmas(
                navController = navController
            )

        }

        composable("calendario") {

            PantallaCalendario(
                navController = navController
            )

        }

    }

}