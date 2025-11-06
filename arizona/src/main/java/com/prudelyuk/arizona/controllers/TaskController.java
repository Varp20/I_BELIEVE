package com.prudelyuk.arizona.controllers;

import com.prudelyuk.arizona.services.TaskService;
import com.prudelyuk.arizona.enteties.Task;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin

public class TaskController {
    @Autowired
    private TaskService taskService;

    @GetMapping("alltasks")
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }
    @GetMapping("/hello")
    public String nkuu() {
        return "nkuu";
    }

    @GetMapping("/hello1")
    public String moai() {
        return "moai";
    }

    @GetMapping("/tank")
    public String tank() {
        return "tank";
    }

}
