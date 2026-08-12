package com.task.management.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "aboutus")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AboutModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long aboutId;

    private String aboutTitle;
    private String aboutDescription;
    private String aboutPicture;
    private String aboutBulletTitle;
    private String aboutBulletDescription;

    public AboutModel(String aboutTitle, String aboutDescription, String aboutPicture, String aboutBulletTitle,
            String aboutBulletDescription) {
        this.aboutTitle = aboutTitle;
        this.aboutDescription = aboutDescription;
        this.aboutPicture = aboutPicture;
        this.aboutBulletTitle = aboutBulletTitle;
        this.aboutBulletDescription = aboutBulletDescription;
    }

    public AboutModel(String aboutBulletTitle, String aboutBulletDescription) {
        this.aboutBulletTitle = aboutBulletTitle;
        this.aboutBulletDescription = aboutBulletDescription;
    }


    

    
}
