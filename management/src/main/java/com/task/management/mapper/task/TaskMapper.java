package com.task.management.mapper.task;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Component;

import com.task.management.dto.task.TaskDto;
import com.task.management.dto.task.TaskMediaDto;
import com.task.management.model.task.TaskMediaModel;
import com.task.management.model.task.TaskModel;

@Component
public class TaskMapper {
    

    //toEntity is used for converting DTO to Model/Entity
    public TaskModel toEntity(TaskDto taskDto){
        
        TaskModel task = new TaskModel();

        task.setTaskId(""+ new Date().hashCode() +"");

        task.setTastTitle(taskDto.getTaskTitle());

        task.setTaskDescription(taskDto.getTaskDescription());

        task.setTaskCategory(taskDto.getTaskCategory());

        task.setTaskPriority(taskDto.getTaskPriority());

        task.setNumberOfMembers(taskDto.getNumberOfMembers());

        task.setDateOfStart(taskDto.getDateOfStart());

        task.setTaskCompletionDate(taskDto.getDateOfCompeletion());

        for(TaskMediaDto t : taskDto.getTaskMedia()){

            TaskMediaModel media = new TaskMediaModel();

            media.setTaskMediaName(t.getMediaName());

            media.setMediaStatus("active");  

            task.addMedia(media);

        }

        return task;
    }

    //convert entity to dto
    public TaskDto toDto(TaskModel task){
        TaskDto dto = new TaskDto();
        // dto.setUserId(task.getUserId());
        dto.setTaskTitle(task.getTastTitle());
        dto.setTaskDescription(task.getTaskDescription());
        dto.setTaskId(task.getTaskId());
        dto.setTaskCategory(task.getTaskCategory());
        dto.setDateOfCompeletion(task.getTaskCompletionDate());

        List<TaskMediaDto> medias = new ArrayList<>();

        for(TaskMediaModel m : task.getTaskMedias()){
            TaskMediaDto media = new TaskMediaDto();
            media.setMediaName(m.getTaskMediaName());
            media.setId(m.getId());
            medias.add(media);
        }

        dto.setTaskMedia(medias);

        return dto;
    }

}
