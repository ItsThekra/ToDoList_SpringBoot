package com.example.todoapp.services;
import com.example.todoapp.models.Task;
import com.example.todoapp.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class TaskServices {

    private final TaskRepository taskRepository;

    public TaskServices(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public void addTask(String title) {
        // ابغئ اضيف المحتويات في الحجدول .. لازم يكونو موجودين كلهم
        Task task = new Task();
        task.setTitle(title);
        task.setCompleted(false);
        // حفظها في db
        taskRepository.save(task);
    }

    public void deleteTask(long id) {
        taskRepository.deleteById(id);
    }

    public void toggleTask(long id) throws IllegalAccessException {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalAccessException("Invalid task id"));
        // found it
        task.setCompleted(!task.isCompleted()); // make it T
        taskRepository.save(task); // update db


    }
}
// هنا تكتب بعض تعليمات للتعديل على قواعد البيانات