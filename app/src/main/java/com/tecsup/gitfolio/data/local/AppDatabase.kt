package com.tecsup.gitfolio.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.tecsup.gitfolio.data.local.dao.RepoDao
import com.tecsup.gitfolio.data.local.entity.RepoEntity

@Database(
    entities = [RepoEntity::class],
    version  = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun repoDao(): RepoDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "gitfolio_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}