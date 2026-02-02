package br.com.dnd.ToDoListLogin.dependencyInjection

import androidx.room.Room
import br.com.dnd.ToDoListLogin.authentication.FirebaseAuthRepository
import br.com.dnd.ToDoListLogin.database.MinhasTarefasDatabase
import br.com.dnd.ToDoListLogin.repositories.TasksRepository
import br.com.dnd.ToDoListLogin.repositories.UsersRepository
import br.com.dnd.ToDoListLogin.ui.viewmodels.SignInViewModel
import br.com.dnd.ToDoListLogin.ui.viewmodels.SignUpViewModel
import br.com.dnd.ToDoListLogin.ui.viewmodels.TaskFormViewModel
import br.com.dnd.ToDoListLogin.ui.viewmodels.TasksListViewModel
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val appModule = module {
    viewModelOf(::TaskFormViewModel)
    viewModelOf(::TasksListViewModel)
    viewModelOf(::SignInViewModel)
    viewModelOf(::SignUpViewModel)
}

/** Gemini - início
 * Prompt: temos um projeto em kotlin, de uma
 * To Do list com cadastro e login atras do firebase.
 * Preciso implementar uma forma de vincular as tasks que estão salvas no room com a autenticação do firebase
 * (tasks cadastradas em um usuário, so devem aparecer para ele)
 *
 */
val storageModule = module {
    singleOf(::UsersRepository)
    singleOf(::FirebaseAuthRepository)


    single { TasksRepository(get(), get()) }

    single {
        Room.databaseBuilder(
            androidContext(),
            MinhasTarefasDatabase::class.java, "minhas-tarefas.db"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    single { get<MinhasTarefasDatabase>().taskDao() }
}

/** Gemini - final */

val firebaseModule = module {
    single {
        Firebase.auth
    }
}