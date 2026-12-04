package com.example.myapplication_3.presentation.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication_3.data.local.SessionManager
import com.example.myapplication_3.data.repository.SaveProfileRepository
import com.example.myapplication_3.presentation.ui.screen.ProfileScreen
import com.example.myapplication_3.presentation.ui.screen.SearchScreen
import com.example.myapplication_3.presentation.viewmodel.ProfileViewModel

@Composable
fun MainScreen(
    onLogout: () -> Unit // Коллбэк для выхода из аккаунта
) {
    // Создаем ОТДЕЛЬНЫЙ навигатор для вкладок (Главная, Поиск, Профиль)
    val innerNavController = rememberNavController()

    Scaffold(
        bottomBar = {
            BottomNavigationBar(navController = innerNavController)
        }
    ) { innerPadding ->
        NavHost(
            navController = innerNavController,
            startDestination = Routes.HOME,
            modifier = Modifier.padding(innerPadding) // Обязательно, чтобы контент не лез под панель
        ) {
            composable(Routes.HOME) {
                // Ваш экран главной
                // HomeScreen()
                Text("Экран Главной")
            }
            composable(Routes.SEARCH) {
                SearchScreen()
            }
            composable(Routes.PROFILE) {
                // 1. Получаем контекст (только здесь!)
                val context = LocalContext.current.applicationContext
                val sessionManager = SessionManager(context)
                val repositoryProfile = SaveProfileRepository(context, sessionManager)

                // 2. Создаем ViewModel через фабрику
                val profileViewModel: ProfileViewModel = viewModel(
                    factory = object : ViewModelProvider.Factory {
                        override fun <T : ViewModel> create(modelClass: Class<T>): T {
                            return ProfileViewModel(repositoryProfile, sessionManager) as T
                        }
                    }
                )

                // 3. Передаем во ViewModel в UI
                ProfileScreen(
                    viewModel = profileViewModel,
                    onLogout = onLogout
                )
            }
        }
    }
}