package com.Dhanraj.joblisting.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Dhanraj.joblisting.model.Post;
import com.Dhanraj.joblisting.repository.PostRepository;
import com.Dhanraj.joblisting.repository.SearchRepository;

@RestController
public class PostController {

    @Autowired
    PostRepository repo;

    @Autowired
    SearchRepository searchRepo;

    @PostMapping("/postjob")
    public Post addPost(@RequestBody Post post) {
        return repo.save(post);
    }

    @GetMapping("/getalljobs")
    public List<Post> getAllPosts() {
        return repo.findAll();
    }

    @GetMapping("/search/{text}")
    public List<Post> search(@PathVariable String text) {
        return searchRepo.findByText(text);
    }
}
