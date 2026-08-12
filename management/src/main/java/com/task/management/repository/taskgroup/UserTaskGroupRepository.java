package com.task.management.repository.taskgroup;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.task.management.model.task.TaskGroupModel;
import com.task.management.model.task.UserTaskGroup;

public interface UserTaskGroupRepository extends JpaRepository<UserTaskGroup, Long> {
    List<UserTaskGroup> findByTaskGroupModel(TaskGroupModel taskGroupModel);
    boolean existsByUser_UserIdAndTaskGroupModel_TaskBoxId(String userId, long taskBoxId);
}
