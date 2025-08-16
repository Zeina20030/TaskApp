import androidx.lifecycle.ViewModel
import com.example.mytask.dao.AttachmentDao
import com.example.mytask.dao.TaskDao
import com.example.mytask.entities.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import androidx.lifecycle.viewModelScope   // <-- ADD THIS
import com.example.mytask.entities.Attachment
import kotlinx.coroutines.launch   // <-- Needed for launch
import kotlinx.coroutines.flow.asStateFlow

class TaskViewModel(
    private val taskDao: TaskDao,
    private val attachmentDao: AttachmentDao   // <-- Add this
) : ViewModel() {

    var currentProjectId: Int = 0

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    fun loadTasks(projectId: Int) {
        currentProjectId = projectId
        viewModelScope.launch {
            taskDao.getTasksFlow(projectId).collect {
                _tasks.value = it
            }
        }
    }

    fun addTask(description: String) {
        viewModelScope.launch {
            val task = Task(description = description, projectId = currentProjectId)
            val taskId = taskDao.insertTask(task)
            _tasks.value = _tasks.value + task.copy(id = taskId.toInt())
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            taskDao.deleteTask(task)
            _tasks.value = _tasks.value.filter { it.id != task.id }
        }
    }

    fun toggleTaskCompletion(task: Task) {
        viewModelScope.launch {
            val updatedTask = task.copy(completed = !task.completed)
            taskDao.updateTask(updatedTask)
            _tasks.value = _tasks.value.map {
                if (it.id == updatedTask.id) updatedTask else it
            }
        }
    }

    // Fixed method
    fun addAttachment(taskId: Int, filePath: String) {
        viewModelScope.launch {
            val attachment = Attachment(taskId = taskId, filePath = filePath)
            attachmentDao.insertAttachment(attachment)  // <-- use AttachmentDao
        }
    }
}
