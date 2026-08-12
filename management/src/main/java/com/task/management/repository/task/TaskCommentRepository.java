package com.task.management.repository.task;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.task.management.model.task.TaskCommentModel;

public interface TaskCommentRepository extends JpaRepository<TaskCommentModel, Long> {
    List<TaskCommentModel> findByTask_TaskIdOrderByIdAsc(String taskId);
}
