package com.task.management.dto.task;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class TaskCommentDto {
    //
    private long id;
    private String taskId;
    private String comment;
    private String from;//who comment on that task return user_id

}
