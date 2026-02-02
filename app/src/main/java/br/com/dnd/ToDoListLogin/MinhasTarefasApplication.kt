package br.com.dnd.ToDoListLogin

import android.app.Application
import br.com.dnd.ToDoListLogin.dependencyInjection.appModule
import br.com.dnd.ToDoListLogin.dependencyInjection.firebaseModule
import br.com.dnd.ToDoListLogin.dependencyInjection.storageModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class MinhasTarefasApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger(Level.DEBUG)
            androidContext(this@MinhasTarefasApplication)
            modules(
                appModule,
                storageModule,
                firebaseModule
            )
        }
    }
}