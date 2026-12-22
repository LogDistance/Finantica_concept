package com.example.finanticaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.finanticaapp.components.BottomBar
import com.example.finanticaapp.naviagtion.AppNavigation
import com.example.finanticaapp.naviagtion.Routes
import com.example.finanticaapp.ui.theme.FinanticaAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FinanticaAppTheme(darkTheme = true, dynamicColor = false) {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                val topLevelRoutes = setOf(
                    Routes.HOME,
                    Routes.CARD,
                    Routes.ANALYTICS
                )
                val showBottomBar = currentRoute == null || currentRoute in topLevelRoutes

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFF0F131D))
                ) {
                    AppNavigation(navController = navController)

                    // Плавное появление/скрытие BottomBar поверх контента без пересчета макета экрана
                    AnimatedVisibility(
                        visible = showBottomBar,
                        modifier = Modifier.align(Alignment.BottomCenter),
                        enter = fadeIn(tween(180)) + slideInVertically(tween(180)) { it / 2 },
                        exit = fadeOut(tween(150)) + slideOutVertically(tween(150)) { it / 2 }
                    ) {
                        BottomBar(navController = navController)
                    }
                }
            }
        }
    }
}
