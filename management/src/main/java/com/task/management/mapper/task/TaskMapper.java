package com.task.management.mapper.task;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.task.management.dto.task.TaskDto;
import com.task.management.dto.task.TaskMediaDto;
import com.task.management.model.task.TaskMediaModel;
import com.task.management.model.task.TaskModel;
import com.task.management.model.task.TaskStatusEnum;

@Component
public class TaskMapper {

    public TaskModel toEntity(TaskDto taskDto) {
        TaskModel task = new TaskModel();
        task.setTaskId(UUID.randomUUID().toString());
        apply(task, taskDto);
        return task;
    }

    /** Applies request fields to an existing/new task without replacing its identity or owner. */
    public void apply(TaskModel task, TaskDto taskDto) {
        task.setTastTitle(taskDto.getTaskTitle());
        task.setTaskDescription(taskDto.getTaskDescription());
        task.setTaskCategory(taskDto.getTaskCategory());
        task.setTaskPriority(taskDto.getTaskPriority());
        task.setNumberOfMembers(taskDto.getNumberOfMembers());
        task.setDateOfStart(taskDto.getDateOfStart());
        task.setTaskCompletionDate(taskDto.getDateOfCompeletion());

        if (taskDto.getTaskStatus() != null && !taskDto.getTaskStatus().isBlank()) {
            try {
                task.setTaskStatus(TaskStatusEnum.valueOf(taskDto.getTaskStatus().toUpperCase()));
            } catch (IllegalArgumentException ignored) {
                // Keep the existing status when an unknown value is supplied.
            }
        }

        if (taskDto.getTaskMedia() != null) {
            task.getTaskMedias().clear();
            for (TaskMediaDto mediaDto : taskDto.getTaskMedia()) {
                if (mediaDto.getMediaName() == null || mediaDto.getMediaName().isBlank()) {
                    continue;
                }
                TaskMediaModel media = new TaskMediaModel();
                media.setTaskMediaName(mediaDto.getMediaName());
                media.setMediaStatus("active");
                task.addMedia(media);
            }
        }
    }

    public TaskDto toDto(TaskModel task) {
        if (task == null) {
            return null;
        }
        TaskDto dto = new TaskDto();
        dto.setTaskTitle(task.getTastTitle());
        dto.setTaskDescription(task.getTaskDescription());
        dto.setTaskId(task.getTaskId());
        dto.setTaskCategory(task.getTaskCategory());
        dto.setTaskPriority(task.getTaskPriority());
        dto.setNumberOfMembers(task.getNumberOfMembers());
        dto.setTaskStatus(task.getTaskStatus() == null ? null : task.getTaskStatus().name());
        dto.setGroupId(task.getGroupId());
        dto.setDateOfStart(task.getDateOfStart());
        dto.setDateOfCompeletion(task.getTaskCompletionDate());
        dto.setCreatedAt(task.getTaskCreationDate() == null ? null : task.getTaskCreationDate().toString());
        dto.setUserId(task.getUser() == null ? null : task.getUser().getUserId());

        List<TaskMediaDto> medias = new ArrayList<>();
        if (task.getTaskMedias() != null) {
            for (TaskMediaModel m : task.getTaskMedias()) {
                TaskMediaDto media = new TaskMediaDto();
                media.setMediaName(m.getTaskMediaName());
                media.setId(m.getId());
                medias.add(media);
            }
        }
        dto.setTaskMedia(medias);
        return dto;
    }
}
