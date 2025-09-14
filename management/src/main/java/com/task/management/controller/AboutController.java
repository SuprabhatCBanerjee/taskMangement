package com.task.management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task.management.model.AboutModel;
import com.task.management.service.AboutService;



@RestController
public class AboutController {
    
    @Autowired
    private AboutService aService;

    @PostMapping("/about")
    public String about() {
        this.aService.addAbout(new AboutModel("Test About Title", "lorem ipsum dolor sit amet.", "picture_1", "bullet1", "tamaya frx"));
        return "About data saved!";
    }

    @PostMapping("/bullet")
    public String bullet() {
    
        this.aService.addAboutBullet(new AboutModel("bullet 2", "scania"));
        return "About Bullet Saved!";
    }
    
    

}
