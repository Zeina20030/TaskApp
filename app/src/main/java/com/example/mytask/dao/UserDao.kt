package com.example.mytask.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.mytask.entities.User

@Dao
interface UserDao {
    @Insert
    suspend fun insertUser(user: User):Long

    @Query("SELECT * FROM users")
    suspend fun getAllUsers(): List<User>

}