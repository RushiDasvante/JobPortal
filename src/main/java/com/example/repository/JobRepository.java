package com.example.repository;


import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.model.Job;
@Repository
public interface JobRepository extends MongoRepository<Job, String> {

}
