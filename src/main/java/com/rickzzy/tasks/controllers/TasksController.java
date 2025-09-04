package com.rickzzy.tasks.controllers;

import com.rickzzy.tasks.domain.dto.TaskDto;
import com.rickzzy.tasks.domain.entities.Task;
import com.rickzzy.tasks.mappers.TaskMappers;
import com.rickzzy.tasks.services.TaskServices;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping(path = "/task-lists/{task_list_id}/tasks")
public class TasksController {
    private final TaskServices taskServices;
    private final TaskMappers taskMappers;

    public TasksController(TaskServices taskServices, TaskMappers taskMappers) {
        this.taskServices = taskServices;
        this.taskMappers = taskMappers;
    }
    @GetMapping
    public List<TaskDto> listTasks(@PathVariable("task_list_id")UUID taskListId){
        return taskServices.listTasks(taskListId)
                .stream()
                .map(taskMappers::toDto)
                .toList();
    }
    @PostMapping
    public TaskDto createTask(
            @PathVariable("task_list_id")UUID taskListId,
            @RequestBody TaskDto taskDto){
        Task createdTask = taskServices.createTask(
                taskListId,
                taskMappers.fromDto(taskDto)
        );
        return taskMappers.toDto(createdTask);
    }
    @GetMapping(path = "/{task_id}")
    public Optional<TaskDto> getTask(
            @PathVariable("task_list_id")UUID taskListId,
            @PathVariable("task_id")UUID taskId
    ){
        return taskServices.getTask(taskListId, taskId).map(taskMappers::toDto);
    }
    @PutMapping(path = "/{task_id}")
    public TaskDto updateTask(
            @PathVariable("task_list_id") UUID taskListId,
            @PathVariable("task_id") UUID taskId,
            @RequestBody TaskDto taskDto
    ){
        Task updatedTask = taskServices.updateTask(taskListId, taskId, taskMappers.fromDto(taskDto));
        return taskMappers.toDto(updatedTask);
    }
    @DeleteMapping(path = "/{task_id}")
    public void deleteTask(
            @PathVariable("task_list_id") UUID taskListId,
            @PathVariable("task_id") UUID taskId
    ){
        taskServices.deleteTask(taskListId, taskId);
    }
}
