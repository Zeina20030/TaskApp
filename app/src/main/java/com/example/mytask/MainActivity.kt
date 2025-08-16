package com.example.mytask

import TaskViewModel
import TaskViewModelFactory
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mytask.entities.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import androidx.sqlite.db.SimpleSQLiteQuery

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = DatabaseInstance.getDatabase(this)
        val taskFactory = TaskViewModelFactory(db.taskDao(), db.attachmentDao())
        val projectFactory = ProjectViewModelFactory(db.projectDao())

        lifecycleScope.launch(Dispatchers.IO) {
            val userId = db.userDao().getAllUsers().firstOrNull()?.id ?: run {
                val newUser = User(name = "Zeina", email = "zeina@yahoo.com")
                val id = db.userDao().insertUser(newUser).toInt()
                Log.d("DB_INIT", "Inserted User ID: $id")
                id
            }

            if (userId <= 0) return@launch

            val projectId = db.projectDao().getAllProjectsOnce().firstOrNull()?.id ?: run {
                val newProject = Project(title = "Mobile App", ownerId = userId)
                val id = db.projectDao().insertProject(newProject).toInt()
                Log.d("DB_INIT", "Inserted Project ID: $id")
                id
            }

            if (projectId <= 0) return@launch
            val taskId = db.taskDao().getAllTasks().firstOrNull()?.id ?: run {
                val newTask = Task(description = "Design UI", projectId = projectId)
                val id = try {
                    db.taskDao().insertTask(newTask).toInt()
                } catch (e: Exception) {
                    Log.e("DB_INIT", "Failed to insert Task: ${e.message}")
                    0
                }
                Log.d("DB_INIT", "Inserted Task ID: $id")
                id
            }
            if (taskId > 0 && db.attachmentDao().getAllAttachments().isEmpty()) {
                val attachment = Attachment(filePath = "/path/to/file.png", taskId = taskId)
                db.attachmentDao().insertAttachment(attachment)
                Log.d("DB_INIT", "Inserted attachment for Task ID: $taskId")
            }


            val iterations = 100

            val startRoom = System.nanoTime()
            repeat(iterations) {
                db.projectDao().getProjectsWithMoreThan3Tasks()
            }
            val endRoom = System.nanoTime()
            val roomTime = endRoom - startRoom
            Log.d("PERF", "Room query: ${roomTime}ns")

            val rawQuery = SimpleSQLiteQuery(
                """
                SELECT p.* FROM projects p
                INNER JOIN tasks t ON p.id = t.projectId
                GROUP BY p.id
                HAVING COUNT(t.id) > 3
                """
            )
            val startRaw = System.nanoTime()
            repeat(iterations) {
                db.projectDao().getProjectsRaw(rawQuery)
            }
            val endRaw = System.nanoTime()
            val rawTime = endRaw - startRaw
            Log.d("PERF", "Raw query: ${rawTime}ns")

            Log.d("PERF_REPORT", "Performance Comparison (100 runs):\n" +
                    "Room Query = ${roomTime} ns\n" +
                    "Raw Query = ${rawTime} ns")
        }

        setContent {
            MyTaskTheme {
                val projectViewModel: ProjectViewModel = viewModel(factory = projectFactory)
                val taskViewModel: TaskViewModel = viewModel(factory = taskFactory)

                projectViewModel.allProjectsLiveData.observe(this) { projects ->
                    Log.d("LIVE_DATA", "Projects LiveData: $projects")
                    if (projects.isNotEmpty()) {
                        val firstProjectId = projects.first().id
                        taskViewModel.loadTasks(firstProjectId)  // Load tasks safely
                    }
                }

                lifecycleScope.launchWhenStarted {
                    taskViewModel.tasks.collectLatest { tasks ->
                        Log.d("TASKS_FLOW", "Tasks: $tasks")
                    }
                }

                TaskScreen(projectViewModel, taskViewModel)
            }
        }
    }
}
