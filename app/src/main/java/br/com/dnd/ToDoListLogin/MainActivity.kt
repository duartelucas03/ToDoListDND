package br.com.dnd.ToDoListLogin

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import br.com.dnd.ToDoListLogin.ui.navigation.authGraph
import br.com.dnd.ToDoListLogin.ui.navigation.authGraphRoute
import br.com.dnd.ToDoListLogin.ui.navigation.homeGraph
import br.com.dnd.ToDoListLogin.ui.navigation.navigateToEditTaskForm
import br.com.dnd.ToDoListLogin.ui.navigation.navigateToHomeGraph
import br.com.dnd.ToDoListLogin.ui.navigation.navigateToNewTaskForm
import br.com.dnd.ToDoListLogin.ui.navigation.navigateToSignIn
import br.com.dnd.ToDoListLogin.ui.navigation.navigateToSignUp
import br.com.dnd.ToDoListLogin.ui.theme.MinhasTarefasTheme
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

private const val TAG = "MainActivity"

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val auth = Firebase.auth
        Log.i(TAG, "onCreate usuario atual: ${auth.currentUser}")

        setContent {
            MinhasTarefasTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = authGraphRoute
                ) {
                    authGraph(
                        onNavigateToHomeGraph = {
                            navController.navigateToHomeGraph(it)
                        }, onNavigateToSignIn = {
                            navController.navigateToSignIn(it)
                        },
                        onNavigateToSignUp = {
                            navController.navigateToSignUp()
                        }
                    )
                    homeGraph(
                        onNavigateToNewTaskForm = {
                            navController.navigateToNewTaskForm()
                        }, onNavigateToEditTaskForm = { task ->
                            navController.navigateToEditTaskForm(task)
                        }, onPopBackStack = {
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }

}
