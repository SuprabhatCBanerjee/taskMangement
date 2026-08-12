package com.task.management.service.taskgroup;

import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.task.management.model.task.TaskGroupModel;
import com.task.management.model.task.TaskModel;
import com.task.management.model.task.UserIdRequest;
import com.task.management.model.task.UserTaskGroup;
import com.task.management.model.user.UserModel;
import com.task.management.repository.task.TaskRepository;
import com.task.management.repository.taskgroup.TaskGroupRepository;
import com.task.management.repository.taskgroup.UserTaskGroupRepository;
import com.task.management.repository.user.UserRepository;

@Service
public class TaskGroupService {

    private final TaskGroupRepository groupRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final UserTaskGroupRepository userTaskGroupRepository;

    public TaskGroupService(TaskGroupRepository groupRepository, TaskRepository taskRepository, UserRepository userRepository, UserTaskGroupRepository userTaskGroupRepository) {
        this.groupRepository = groupRepository;
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.userTaskGroupRepository = userTaskGroupRepository;
    }

    @Transactional
    public TaskGroupModel create(String taskId) {
        UserModel current = currentUser();
        TaskModel task = taskRepository.findByTaskId(taskId);
        if (current == null || task == null || task.getUser() == null || !current.getUserId().equals(task.getUser().getUserId())) return null;
        return groupRepository.findByTask(task).orElseGet(() -> {
            TaskGroupModel group = new TaskGroupModel();
            group.setTask(task);
            return groupRepository.save(group);
        });
    }

    @Transactional(readOnly = true)
    public TaskGroupModel get(String taskId) {
        TaskModel task = taskRepository.findByTaskId(taskId);
        if (task == null || !isOwner(task)) return null;
        return groupRepository.findByTask(task).orElse(null);
    }

    @Transactional
    public boolean addMember(long groupId, UserIdRequest request) {
        TaskGroupModel group = groupRepository.findById(groupId).orElse(null);
        UserModel current = currentUser();
        UserModel member = request == null ? null : userRepository.findByUserId(request.getUserId());
        if (group == null || current == null || member == null || group.getTask() == null || !isOwner(group.getTask())) return false;
        if (userTaskGroupRepository.existsByUser_UserIdAndTaskGroupModel_TaskBoxId(member.getUserId(), groupId)) return true;

        UserTaskGroup link = new UserTaskGroup();
        link.setUser(member);
        link.setTaskGroupModel(group);
        link.setJoindedAt(java.time.LocalDateTime.now());
        userTaskGroupRepository.save(link);
        return true;
    }

    @Transactional(readOnly = true)
    public List<UserTaskGroup> getMembers(long groupId) {
        TaskGroupModel group = groupRepository.findById(groupId).orElse(null);
        if (group == null || group.getTask() == null || !isOwner(group.getTask())) return List.of();
        return userTaskGroupRepository.findByTaskGroupModel(group);
    }

    private boolean isOwner(TaskModel task) {
        UserModel current = currentUser();
        return current != null && task.getUser() != null && current.getUserId().equals(task.getUser().getUserId());
    }

    private UserModel currentUser() {
        if (SecurityContextHolder.getContext().getAuthentication() == null) return null;
        return userRepository.findByUsername(SecurityContextHolder.getContext().getAuthentication().getName());
    }
}
