package com.Dhanraj.joblisting.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.Dhanraj.joblisting.model.Post;

public interface PostRepository extends MongoRepository<Post, String> {

}

