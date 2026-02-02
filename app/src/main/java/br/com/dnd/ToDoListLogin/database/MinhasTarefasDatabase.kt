package br.com.dnd.ToDoListLogin.database

import androidx.room.Database
import androidx.room.RoomDatabase
import br.com.dnd.ToDoListLogin.database.dao.TaskDao
import br.com.dnd.ToDoListLogin.database.entities.TaskEntity

@Database(entities = [TaskEntity::class], version = 2)
abstract class MinhasTarefasDatabase : RoomDatabase() {

    abstract fun taskDao(): TaskDao

}