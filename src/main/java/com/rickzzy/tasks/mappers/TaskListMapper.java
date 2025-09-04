package com.rickzzy.tasks.mappers;

import com.rickzzy.tasks.domain.dto.CreateTaskListDto;
import com.rickzzy.tasks.domain.dto.TaskListDto;
import com.rickzzy.tasks.domain.entities.TaskList;

public interface TaskListMapper {
    TaskList fromDto(TaskListDto taskListDto);
    TaskListDto toDto(TaskList taskList);
    TaskList fromCreateDto(CreateTaskListDto dto);
}
