package data

import android.app.Application
import data.database.AppDatabase
import data.database.DatabaseInitializer
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class CocktailApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        GlobalScope.launch {
            val database = AppDatabase.getInstance(this@CocktailApplication)
            val initializer = DatabaseInitializer(database.cocktailDao())
            initializer.initialize()
        }
    }
}