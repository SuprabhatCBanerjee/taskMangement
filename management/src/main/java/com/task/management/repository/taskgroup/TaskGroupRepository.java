package com.task.management.repository.taskgroup;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.task.management.model.task.TaskGroupModel;
import com.task.management.model.task.TaskModel;

public interface TaskGroupRepository extends JpaRepository<TaskGroupModel, Long> {
    Optional<TaskGroupModel> findByTask(TaskModel task);
}
