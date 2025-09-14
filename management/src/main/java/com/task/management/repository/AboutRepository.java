package com.task.management.repository;

import org.springframework.data.repository.CrudRepository;

import com.task.management.model.AboutModel;

public interface AboutRepository extends CrudRepository<AboutModel, Long>{
    
}
