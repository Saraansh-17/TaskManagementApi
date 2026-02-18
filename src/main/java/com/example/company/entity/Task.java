package com.example.company.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String taskName;

    @Column(nullable = false)
    private LocalDateTime compDate;

    @Column
    private String status = "Pending";

    @Column
    private String description;

    public Task() {
    }

    public Task(String taskName, LocalDateTime compDate, String status, String desc) {
        this.taskName = taskName;
        this.compDate = compDate;
        this.status = status;
        this.description = desc;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public LocalDateTime getCompDate() {
        return compDate;
    }

    public void setCompDate(LocalDateTime compDate) {
        this.compDate = compDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDesc() {
        return description;
    }

    public void setDesc(String desc) {
        this.description = desc;
    }
}
