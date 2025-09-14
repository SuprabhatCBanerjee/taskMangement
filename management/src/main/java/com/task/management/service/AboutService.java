package com.task.management.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.task.management.model.AboutModel;
import com.task.management.repository.AboutRepository;

@Component
public class AboutService {

    @Autowired 
    private AboutRepository aboutRepo;

    public void addAbout(AboutModel about){
        this.aboutRepo.save(about);
    }

    public void addAboutBullet(AboutModel bullet){
        this.aboutRepo.save(bullet);
    }
}
