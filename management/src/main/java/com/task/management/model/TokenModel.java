package com.task.management.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "tokenBox")

@Getter
@Setter

@NoArgsConstructor
@AllArgsConstructor

@ToString

public class TokenModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String userId;
    private String token;
    private String username;
    private long userBaseId;

    public TokenModel(long userBaseId,String userId, String token, String username) {
        this.userBaseId = userBaseId;
        this.userId = userId;
        this.token = token;
        this.username = username;
    }
    
}
