package com.rickzzy.tasks.mappers.impl;

import com.rickzzy.tasks.domain.dto.TaskDto;
import com.rickzzy.tasks.domain.entities.Task;
import com.rickzzy.tasks.mappers.TaskMappers;
import org.springframework.stereotype.Component;

@Component
public class TaskMapperImpl implements TaskMappers {
    @Override
    public Task fromDto(TaskDto taskDto) {
        return new Task(
                taskDto.id(),
                taskDto.title(),
                taskDto.description(),
                taskDto.dueDate(),
                taskDto.status(),
                null,
                taskDto.priority(),
                null,
                null
        );
    }

    @Override
    public TaskDto toDto(Task task) {
        return new TaskDto(
                task.getID(),
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                task.getPriority(),
                task.getStatus()
        );
    }
}
