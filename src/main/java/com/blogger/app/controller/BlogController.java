package com.blogger.app.controller;

import com.blogger.app.entity.Blog;
import com.blogger.app.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BlogController {

    @Autowired
    BlogService blogService;

    @GetMapping("/blogs")
    private List<Blog> getAllBlogs() {
        return blogService.getAllBlogs();
    }

    @PostMapping("/blogs")
    private Blog createBlog(@RequestBody Blog blog) {
        return blogService.createBlog(blog);
    }
}
