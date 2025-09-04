package com.rickzzy.tasks.mappers;

import com.rickzzy.tasks.domain.dto.TaskDto;
import com.rickzzy.tasks.domain.entities.Task;

public interface TaskMappers {
    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);
}
