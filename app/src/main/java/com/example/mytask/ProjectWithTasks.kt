package com.example.mytask

import androidx.room.Embedded
import androidx.room.Relation
import com.example.mytask.entities.Project
import com.example.mytask.entities.Task

data class ProjectWithTasks(
    @Embedded val project: Project,
    @Relation(
        parentColumn = "id",
        entityColumn = "projectId"
    )
    val tasks: List<Task>
)
