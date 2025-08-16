package com.example.mytask

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.mytask.dao.AttachmentDao
import com.example.mytask.dao.ProjectDao
import com.example.mytask.dao.TaskDao
import com.example.mytask.dao.UserDao
import com.example.mytask.entities.User
import com.example.mytask.entities.Task
import com.example.mytask.entities.Attachment
import com.example.mytask.entities.Project



@Database(
    entities = [User::class, Project::class, Task::class, Attachment::class],
    version = 2,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun projectDao(): ProjectDao
    abstract fun taskDao(): TaskDao
    abstract fun attachmentDao(): AttachmentDao
}
