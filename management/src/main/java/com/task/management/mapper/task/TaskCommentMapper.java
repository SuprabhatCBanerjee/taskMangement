package com.task.management.mapper.task;

import org.springframework.stereotype.Component;

import com.task.management.dto.task.TaskCommentDto;
import com.task.management.model.task.TaskCommentModel;

@Component
public class TaskCommentMapper {
    //
    public TaskCommentModel toEntity(TaskCommentDto taskCommentDto){
        TaskCommentModel taskCommentModel = new TaskCommentModel();
        taskCommentModel.setComment(taskCommentDto.getComment());
        return taskCommentModel;
    }

    //
    public TaskCommentDto toDto(TaskCommentModel taskCommentModel){
        TaskCommentDto dto = new TaskCommentDto();
        dto.setComment(taskCommentModel.getComment());
        return dto;
    }
}
