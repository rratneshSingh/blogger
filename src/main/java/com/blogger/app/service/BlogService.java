package com.blogger.app.service;

import com.blogger.app.entity.Blog;
import com.blogger.app.repository.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BlogService {

    @Autowired
    BlogRepository blogRepository;

    public List<Blog> getAllBlogs() {
        return blogRepository.findAll();
    }

    public Blog createBlog(Blog blog) {
        try {
            return blogRepository.save(blog);
        } catch (Exception e) {
            return null;
        }
    }

    public String deleteBlog(Long id) {
        try {
            boolean exist = blogRepository.existsById(id);
            if (exist) {
                blogRepository.deleteById(id);
            } else {
                return "Blog does not exists";
            }
            return "Successfully Deleted";
        } catch (Exception e) {
            return "Something went wrong";
        }
    }
}
