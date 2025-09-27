package com.example.blog_app_apis.Services;

import com.example.blog_app_apis.Entity.User;
import com.example.blog_app_apis.Exceptions.ResourcenotfoundException;
import com.example.blog_app_apis.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustumerDetailService implements UserDetailsService {
    @Autowired
    private UserRepo userRepo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = null;
        try {
            user = userRepo.findByEmail(username).orElseThrow(() -> new ResourcenotfoundException("User", "Email" + username, 0));
        } catch (ResourcenotfoundException e) {
            throw new RuntimeException(e);
        }
        return user;
    }
}
