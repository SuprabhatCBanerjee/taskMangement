package com.task.management.mapper.task;

import org.springframework.stereotype.Component;

import com.task.management.dto.task.TaskCommentDto;
import com.task.management.model.task.TaskCommentModel;

@Component
public class TaskCommentMapper {
    public TaskCommentModel toEntity(TaskCommentDto dto) {
        TaskCommentModel model = new TaskCommentModel();
        model.setComment(dto.getComment());
        return model;
    }

    public TaskCommentDto toDto(TaskCommentModel model) {
        TaskCommentDto dto = new TaskCommentDto();
        dto.setId(model.getId());
        dto.setTaskId(model.getTask() == null ? null : model.getTask().getTaskId());
        dto.setComment(model.getComment());
        dto.setFrom(model.getUser() == null ? null : model.getUser().getUserId());
        return dto;
    }
}
