package com.example.company.controller;

import com.example.company.entity.Task;
import com.example.company.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {

    @Autowired
    private TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService= taskService;
    }

    @GetMapping("/showAll")
    public List<Task> showTask(){
        return this.taskService.showAll();
    }
    @PostMapping("/create")
    public String create(@RequestBody Task task){
         return this.taskService.create(task);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        return this.taskService.delete(id);
    }

    @PutMapping("/update/{id}")
    public String update(@PathVariable long id, @RequestBody Task task){
        return this.taskService.updateTask(id, task);
    }

    @GetMapping("/search")
    public Page<Task> search(
            @RequestParam String key,
            @RequestParam(defaultValue = "0") int pageNum,
            @RequestParam(defaultValue = "5") int size){
        return taskService.search(key, pageNum, size);
    }

    @PutMapping("/bulkUpdate")
    public String bulkUpdate(@RequestParam String oldStatus, @RequestParam String newStatus, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime beforeDate){
        return this.taskService.bulkUpdate(oldStatus, newStatus, beforeDate);

    }

    @GetMapping("/sort")
    public List<Task> sort(){
        return this.taskService.getAllBySort();
    }
}
