package com.example.rc_builder.controller;

import com.example.rc_builder.dto.Post;
import com.example.rc_builder.service.PostService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService service;

    public PostController(PostService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public Post byId(@PathVariable Long id) {
        return service.getPost(id);
    }
}

