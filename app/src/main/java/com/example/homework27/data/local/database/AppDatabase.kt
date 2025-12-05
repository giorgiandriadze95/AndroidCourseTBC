package com.example.homework27.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.homework27.data.local.dao.UserDao
import com.example.homework27.data.local.entity.UserEntity

@Database(entities = [UserEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}