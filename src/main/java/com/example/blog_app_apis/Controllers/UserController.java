package com.example.blog_app_apis.Controllers;

import com.example.blog_app_apis.Entity.User;
import com.example.blog_app_apis.Exceptions.ResourcenotfoundException;
import com.example.blog_app_apis.Payloads.ApiResponse;
import com.example.blog_app_apis.Payloads.UserDTO;
import com.example.blog_app_apis.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;
    //post-create user
    @PostMapping("/")
    public ResponseEntity<UserDTO> createuser(@Valid @RequestBody UserDTO userDTO){
        UserDTO user = userService.createUser(userDTO);
        return  new ResponseEntity<>(user, HttpStatus.CREATED);
    }
    //get user
    @PutMapping("/{userId}")
    public ResponseEntity<UserDTO> updateuser(@Valid @RequestBody User userDTO, @PathVariable Integer userId) throws ResourcenotfoundException {
        UserDTO user = userService.updateUser(userDTO, userId);
        return  new ResponseEntity<>(user, HttpStatus.OK);
    }

    //update user
    @GetMapping("/{userId}")
    public ResponseEntity<UserDTO> getuser(@PathVariable Integer userId) throws ResourcenotfoundException {
        UserDTO user = userService.getUserById(userId);
        return ResponseEntity.ok(user);
    }
    //delete user
    @PreAuthorize("hasRole('ADMIN_USER')")
    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse> deleteuser(@PathVariable Integer userId) throws ResourcenotfoundException {
        userService.deleteUser(userId);
        return  new ResponseEntity<>(new ApiResponse("User Deleted Successfully",true),HttpStatus.OK);
    }
    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        return ResponseEntity.ok(this.userService.getAllUsers());
    }

}
