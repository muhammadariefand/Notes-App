package com.example.notesapp

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// 1. Definisi Database: Daftarkan entity dan versi database
@Database(entities = [Note::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    // 2. DAO Getter: Fungsi abstrak untuk mengakses DAO
    abstract fun noteDao(): NoteDao

    // 3. Singleton Pattern
    companion object {
        // Volatile memastikan perubahan pada INSTANCE segera terlihat oleh thread lain
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            // Jika INSTANCE tidak null, langsung kembalikan.
            // Jika null, buat instance baru di dalam blok synchronized.
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "notes.db" // Nama file database
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}