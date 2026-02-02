package br.com.dnd.ToDoListLogin.repositories

import br.com.dnd.ToDoListLogin.database.dao.TaskDao
import br.com.dnd.ToDoListLogin.database.entities.TaskEntity
import br.com.dnd.ToDoListLogin.models.Task
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.Dispatchers.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class TasksRepository(
    private val dao: TaskDao,
    /** Gemini - início
     * Prompt: temos um projeto em kotlin, de uma
     * To Do list com cadastro e login atras do firebase.
     * Preciso implementar uma forma de vincular as tasks que estão salvas no room com a autenticação do firebase
     * (tasks cadastradas em um usuário, so devem aparecer para ele)
     *
     */
    private val firebaseAuth: FirebaseAuth
) {


    private val currentUserId: String?
        get() = firebaseAuth.currentUser?.uid


    val tasks: Flow<List<Task>>
        get() = currentUserId?.let { uid ->
        dao.findAllByUser(uid).map { entities ->
            entities.map { it.toTask() }
        }
    } ?: emptyFlow()

    suspend fun save(task: Task) = withContext(IO) {
        currentUserId?.let { uid ->
            dao.save(task.toTaskEntity(uid))
        }
    }

    suspend fun toggleIsDone(task: Task) = withContext(IO) {
        currentUserId?.let { uid ->
            val entity = task.copy(isDone = !task.isDone)
                .toTaskEntity(uid)
            dao.save(entity)
        }
    }

    suspend fun delete(id: String) {
        currentUserId?.let { uid ->
            dao.delete(TaskEntity(id = id, title = "", userId = uid))
        }
    }

    fun findById(id: String): Flow<Task?> {
        val uid = currentUserId ?: return emptyFlow()
        return dao.findById(id, uid).map { it?.toTask() }
    }

}

fun Task.toTaskEntity(userId: String) = TaskEntity(
    id = this.id,
    title = this.title,
    description = this.description,
    isDone = this.isDone,
    userId = userId
)

/** Gemini - final **/

fun TaskEntity.toTask() = Task(
    id = this.id,
    title = this.title,
    description = this.description,
    isDone = this.isDone
)

