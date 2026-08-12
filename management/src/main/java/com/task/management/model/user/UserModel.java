package com.task.management.model.user;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.hibernate.annotations.NaturalId;
import com.fasterxml.jackson.annotation.JsonIgnore;

import com.task.management.model.messaging.MessageBoxModel;
import com.task.management.model.messaging.MessageStatusModel;
import com.task.management.model.messaging.UserChatBox;
import com.task.management.model.notification.NotificationModel;
import com.task.management.model.task.TaskModel;
import com.task.management.model.task.UserTaskGroup;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "users")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class UserModel {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private long id;
    
    @NaturalId
    @Column(unique = true, nullable = false)
    private String userId;
    
    private String username;
    private String name;
    private String email;
    private String phone;
    @JsonIgnore
    private String password;
    private String userPic;
    private String designation;
    private String address;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<TaskModel> task;

    
    private String taskId;

    @ManyToMany(mappedBy = "user")
    @JsonIgnore
    private List<RoleModel> role = new ArrayList<>();

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<UserChatBox> userChatBox = new ArrayList<>();


    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<MessageBoxModel> messageBox;


    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<MessageStatusModel> messageStatusModels;

    // @ManyToOne
    // private TaskGroupModel taskGroupModel;
    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<UserTaskGroup> userTaskGroups;



    // <<========for user to user relation================>>
    //Users that *this* user has added (follows or friends)
    @ManyToMany
    @JoinTable(
        name = "user_relation",
        joinColumns = @JoinColumn(name = "u_id"),
        inverseJoinColumns = @JoinColumn(name = "related_user_id")        
    )
    @JsonIgnore
    private Set<UserModel> relatedUsers = new HashSet<>();


    //Users that have added *this* user (follower or friend of)
    @ManyToMany(mappedBy = "relatedUsers")
    @JsonIgnore
    private Set<UserModel> relatedByUsers = new HashSet<>();


    //for notification
    @OneToMany(mappedBy = "recipient")
    @JsonIgnore
    private Set<NotificationModel> receivedNotifications = new HashSet<>();


    @OneToMany(mappedBy = "sender")
    @JsonIgnore
    private Set<NotificationModel> sentNotifications = new HashSet<>();

    //this constructor is used for registration purpose
    public UserModel(String userId, String username, String name, String email, String phone, String password) {
        this.userId = userId;
        this.username = username;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.password = password;
    }


    //used for profile purpose
    public UserModel(long id, String userId, String username, String name, String email, String phone, String userPic,
            String designation, String address) {
        this.id = id;
        this.userId = userId;
        this.username = username;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.userPic = userPic;
        this.designation = designation;
        this.address = address;
    }



    // Check if mutual connection
    public boolean isFriendWith(UserModel user) {
        return relatedUsers.contains(user) && relatedByUsers.contains(user);
    }

    
   
    
    
}
