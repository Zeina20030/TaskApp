package com.example.mytask.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.RawQuery
import androidx.room.Transaction
import androidx.sqlite.db.SupportSQLiteQuery
import com.example.mytask.ProjectWithTasks
import com.example.mytask.entities.Project
import com.example.mytask.entities.Task
import kotlinx.coroutines.flow.Flow

@Dao
interface ProjectDao {
    @Transaction
    @Query("SELECT * FROM projects WHERE id = :projectId")
    fun getProjectWithTasks(projectId: Int): Flow<ProjectWithTasks>

    @Query("SELECT * FROM projects")
    suspend fun getAllProjectsOnce(): List<Project>

    @Query("SELECT * FROM projects")
    fun getAllProjectsFlow(): Flow<List<Project>>

    @Query("SELECT * FROM tasks WHERE projectId = :projectId")
    fun getTasksInProject(projectId: Int): Flow<List<Task>>

    @Insert
    suspend fun insertProject(project: Project): Long


    @Query("SELECT * FROM projects WHERE id IN (SELECT projectId FROM tasks GROUP BY projectId HAVING COUNT(*) > 3)")
    fun getProjectsWithMoreThan3Tasks(): List<Project>

    @RawQuery
    fun getProjectsWithMoreThan3TasksRaw(query: SupportSQLiteQuery): List<Project>

    @RawQuery
    fun getProjectsRaw(query: SupportSQLiteQuery): List<Project>
}