import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.mytask.dao.AttachmentDao
import com.example.mytask.dao.TaskDao

class TaskViewModelFactory(
    private val taskDao: TaskDao,
    private val attachmentDao: AttachmentDao
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TaskViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TaskViewModel(taskDao, attachmentDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
