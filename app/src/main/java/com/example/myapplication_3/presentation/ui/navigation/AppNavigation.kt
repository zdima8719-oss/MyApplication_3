package com.example.myapplication_3.presentation.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication_3.data.local.SessionManager
import com.example.myapplication_3.data.repository.AccountRepositoryImpl
import com.example.myapplication_3.data.repository.SaveProfileRepository
import com.example.myapplication_3.presentation.ui.screen.AuthScreen
import com.example.myapplication_3.presentation.ui.screen.RegisterProfile
import com.example.myapplication_3.presentation.viewmodel.AccountViewModel
import com.example.myapplication_3.presentation.viewmodel.RegisterProfileViewModel

@Composable
fun AppNavigation() {
    val context = LocalContext.current.applicationContext
    val sessionManager = SessionManager(context)

    // Если хотите разлогинивать при каждом запуске — раскомментируйте
    // sessionManager.clearSession()

    val navController = rememberNavController()
    val userId = sessionManager.getUserId()

    // Если ID есть, стартуем сразу с главного экрана, иначе — с авторизации
    val startDestination = if (userId == null) Routes.AUTH else Routes.MAIN

    // Инициализация зависимостей
    val repository = AccountRepositoryImpl(context,sessionManager)
    val repositoryProfile = SaveProfileRepository(context, sessionManager)

    // ViewModel для Авторизации
    val accountViewModel: AccountViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return (AccountViewModel(repository, sessionManager)) as T
            }
        }
    )

    // ViewModel для Профиля
    val registerProfileViewModel: RegisterProfileViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return (RegisterProfileViewModel(repositoryProfile)) as T
            }
        }
    )

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // 1. Экран Входа
        composable(Routes.AUTH) {
            AuthScreen(
                authViewModel = accountViewModel,
                onAuthSuccess = {
                    navController.navigate(Routes.MAIN) {
                        popUpTo(Routes.AUTH) { inclusive = true }
                    }
                },
                onRegisterProfile = {
                    navController.navigate(Routes.REGISTER_PROFILE) {
                        popUpTo(Routes.AUTH) { inclusive = true }
                    }
                }
            )
        }

        // 2. Экран Заполнения Анкеты
        composable(Routes.REGISTER_PROFILE) {
            RegisterProfile(
                regViewModel = registerProfileViewModel,
                onCreateProfile = {
                    navController.navigate(Routes.MAIN) {
                        popUpTo(Routes.AUTH) { inclusive = true }
                    }
                }
            )
        }

        // 3. Главный экран (Контейнер с нижней панелью)
        composable(Routes.MAIN) {
            MainScreen(
                onLogout = {
                    sessionManager.clearSession()
                    navController.navigate(Routes.AUTH) {
                        popUpTo(Routes.MAIN) { inclusive = true }
                    }
                }
            )
        }
    }
}