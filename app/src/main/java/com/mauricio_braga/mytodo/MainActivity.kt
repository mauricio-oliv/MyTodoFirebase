package com.mauricio_braga.mytodo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.google.firebase.auth.FirebaseAuth
import com.mauricio_braga.mytodo.ui.AuthScreen
import com.mauricio_braga.mytodo.ui.theme.MyTodoTheme
import com.mauricio_braga.mytodo.util.Routes
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyTodoTheme {
                val navController = rememberNavController()
                val currentUser = FirebaseAuth.getInstance().currentUser

                // Se o usuário já estiver logado, vai direto para a lista
                val startRoute = if (currentUser != null) Routes.TODO_LIST else Routes.LOGIN

                NavHost(
                    navController = navController,
                    startDestination = startRoute
                ) {
                    // Nova Tela de Login
                    composable(Routes.LOGIN) {
                        AuthScreen(isSignUp = false, onNavigate = { navController.navigate(it) }, onLoginSuccess = {
                            navController.navigate(Routes.TODO_LIST) {
                                popUpTo(Routes.LOGIN) { inclusive = true }
                            }
                        })
                    }

                    // Nova Tela de Cadastro
                    composable(Routes.SIGN_UP) {
                        AuthScreen(isSignUp = true, onNavigate = { navController.navigate(it) }, onLoginSuccess = {
                            navController.navigate(Routes.TODO_LIST) {
                                popUpTo(Routes.SIGN_UP) { inclusive = true }
                            }
                        })
                    }

                    // Sua tela de lista (já existente)
                    composable(Routes.TODO_LIST) {
                        TodoListScreen(
                            onNavigate = {
                                navController.navigate(it.route)
                            }
                        )
                    }

                    // Sua tela de edição (já existente)
                    composable(
                        route = Routes.ADD_EDIT_TODO + "?todoId={todoId}",
                        arguments = listOf(
                            navArgument(name = "todoId") {
                                type = NavType.IntType
                                defaultValue = -1
                            }
                        )
                    ) {
                        AddEditTodoScreen(onPopBackStack = { navController.popBackStack() })
                    }
                }
            }
        }
    }
}