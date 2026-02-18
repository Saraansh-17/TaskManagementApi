package com.example.company.service;

import com.example.company.entity.Task;
import com.example.company.repository.TaskRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepo taskRepo;

    public TaskService(TaskRepo taskRepo){
        this.taskRepo = taskRepo;
    }

    public List<Task> showAll() {
        return  this.taskRepo.findAll();
    }

    public String create(Task task) {
        this.taskRepo.save(task);
        return "Task Created..";
    }

    public String delete(Long id) {
        this.taskRepo.deleteById(id);
        return "Task Deleted Successfully..";
    }

    public String updateTask(long id, Task upTask) {
        Optional<Task> isTask = taskRepo.findById(id);

        if(isTask.isPresent()){
            Task newTask = isTask.get();

            newTask.setTaskName(upTask.getTaskName());
            newTask.setDesc(upTask.getDesc());
            newTask.setCompDate(upTask.getCompDate());
            newTask.setStatus(upTask.getStatus());

            return "Update Successfully....";
        }
        else {
            return "Task Not valid";
        }
    }

    public Page<Task> search(String key, int pageNum, int size) {
        PageRequest pageable = PageRequest.of(pageNum, size);
        return this.taskRepo.findByTaskNameContainingIgnoreCase(key, pageable);
    }

    public String bulkUpdate(String oldStatus, String newStatus, LocalDateTime beforeDate) {
        int val = this.taskRepo.updateStatusByCompDateBefore(oldStatus, newStatus, beforeDate);
        return val + " Updated Successfully";
    }

    public List<Task> getAllBySort() {
        return  this.taskRepo.findAll(Sort.by("compDate"));
    }
}
