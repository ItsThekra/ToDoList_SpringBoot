package com.example.todoapp.controller;
import org.springframework.ui.Model;
import com.example.todoapp.models.Task;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.example.todoapp.services.TaskServices;
import java.util.List;


@Controller
@RequestMapping("/tasks") // URL path that
public class TaskController {
    private final TaskServices taskServices;

    // لما اجيب اشياء من كلاس ثاني اجتاج احقنها اول في كوسنتركتور
    public TaskController(TaskServices taskServices) {
        this.taskServices = taskServices;
    }

    // MVC (Model-View-Controller):
    // the goal of Model here is to pass data from controller to html

    @GetMapping
    public String getTasks(Model model) {
        // servics layer = make featch the data
        List<Task> tasks = taskServices.getAllTasks();
        // model.addAttrubute(attributeName: "tasks", tasks);
        model.addAttribute("tasks", tasks);

        //model.addAttrubute(attributeName: "tasks", tasks);
        return "tasks"; // this is the view
    }

    @PostMapping
    public String addTask(@RequestParam String title) {
        taskServices.addTask(title);
        return "redirect:/tasks"; // to refresh the tasks
    }

    @GetMapping("/{id}/delete")
    public String deleteTask(@PathVariable long id) {
        taskServices.deleteTask(id);
        return "redirect:/tasks"; // to refresh the tasks
    }

    @GetMapping("/{id}/toggle")
    public String toggleTask(@PathVariable long id) throws IllegalAccessException {
        taskServices.toggleTask(id);
        return "redirect:/tasks"; // to refresh the tasks
    }


}

// بعض من مهام الكونتلرولر: يسوي الباث ويحط الميثودز ويربطها ب الخدمات .. لان الخدمات هيا اللي حتسوي الفانكشنز