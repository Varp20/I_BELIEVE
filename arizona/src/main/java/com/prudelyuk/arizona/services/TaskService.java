package com.prudelyuk.arizona.services;

import com.prudelyuk.arizona.enteties.Task;
import com.prudelyuk.arizona.repositories.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
}
