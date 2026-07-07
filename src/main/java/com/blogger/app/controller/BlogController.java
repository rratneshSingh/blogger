package com.blogger.app.controller;

import com.blogger.app.entity.Blog;
import com.blogger.app.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blogs")
public class BlogController {

    @Autowired
    BlogService blogService;

    @GetMapping
    private List<Blog> getAllBlogs() {
        return blogService.getAllBlogs();
    }

    @PostMapping
    private Blog createBlog(@RequestBody Blog blog) {
        return blogService.createBlog(blog);
    }

    @DeleteMapping("/{id}")
    private String deleteBlog(@PathVariable Long id) {
        return blogService.deleteBlog(id);
    }
}
