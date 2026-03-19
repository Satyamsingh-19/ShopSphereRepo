package com.satyam.repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.satyam.entity.User;

@Repository
public interface AuthRepository  extends MongoRepository<User, String>{

}
