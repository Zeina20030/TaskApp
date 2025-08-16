package com.example.mytask

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import com.example.mytask.dao.ProjectDao
import com.example.mytask.entities.Project
import com.example.mytask.entities.Task
import kotlinx.coroutines.flow.Flow

class ProjectViewModel(private val projectDao: ProjectDao) : ViewModel() {

    val allProjectsLiveData: LiveData<List<Project>> =
        projectDao.getAllProjectsFlow().asLiveData()

    fun getTasksForProject(projectId: Int): Flow<List<Task>> {
        return projectDao.getTasksInProject(projectId)
    }
}
