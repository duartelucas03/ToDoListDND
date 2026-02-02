package br.com.dnd.ToDoListLogin.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import br.com.dnd.ToDoListLogin.database.entities.TaskEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    /** Gemini - início
     * Prompt: temos um projeto em kotlin, de uma
     * To Do list com cadastro e login atras do firebase.
     * Preciso implementar uma forma de vincular as tasks que estão salvas no room com a autenticação do firebase
     * (tasks cadastradas em um usuário, so devem aparecer para ele)
     *
     */
    @Query("SELECT * FROM TaskEntity WHERE userId = :userId")
    fun findAllByUser(userId: String): Flow<List<TaskEntity>>

    @Query("SELECT * FROM TaskEntity WHERE id = :id and userId = :userId")
    fun findById(id: String, userId: String): Flow<TaskEntity?>

    /** Gemini - final */

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun save(task: TaskEntity)

    @Delete
    suspend fun delete(task: TaskEntity)

}
