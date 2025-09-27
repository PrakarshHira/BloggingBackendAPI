package com.example.blog_app_apis.Repository;

import com.example.blog_app_apis.Entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepo extends JpaRepository<Role,Integer> {
}
