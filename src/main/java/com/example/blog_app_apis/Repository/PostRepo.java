package com.example.blog_app_apis.Repository;

import com.example.blog_app_apis.Entity.Category;
import com.example.blog_app_apis.Entity.Post;
import com.example.blog_app_apis.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PostRepo extends JpaRepository<Post, Integer> {
    List<Post> findByUser(User user);
    List<Post> findByCategory(Category category);
    @Query("select p from Post p where p.title like :title")
    List<Post> searchByTitleContaining(String title);

}
