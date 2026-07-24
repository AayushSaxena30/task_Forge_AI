package com.company.workspace.controller;

import com.company.workspace.model.Task;
import com.company.workspace.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    @GetMapping("/assignee/{assigneeId}")
    public List<Task> getTasksByAssignee(@PathVariable Long assigneeId) {
        return taskService.getTasksByAssignee(assigneeId);
    }

    @PostMapping("/{taskId}/status")
    public Task updateStatus(@PathVariable Long taskId, @RequestBody Map<String, String> payload) {
        String status = payload.get("status");
        return taskService.updateTaskStatus(taskId, status);
    }

    @PostMapping("/{taskId}/log-hours")
    public Task logHours(@PathVariable Long taskId, @RequestBody Map<String, Double> payload) {
        Double hours = payload.get("hours");
        return taskService.addSpentHours(taskId, hours);
    }

    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskService.createTask(task);
    }
}
