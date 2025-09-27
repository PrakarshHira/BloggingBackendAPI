package com.example.blog_app_apis.Services;

import com.example.blog_app_apis.Entity.Role;
import com.example.blog_app_apis.Entity.User;
import com.example.blog_app_apis.Exceptions.ResourcenotfoundException;
import com.example.blog_app_apis.Payloads.UserDTO;
import com.example.blog_app_apis.Repository.RoleRepo;
import com.example.blog_app_apis.Repository.UserRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private RoleRepo roleRepo;
    public UserDTO createUser(UserDTO userDto){
        User user = dtoToUser(userDto);
        User savedUser = this.userRepo.save(user);
        return userToDto(savedUser);
    }

    public UserDTO updateUser(User user,int userId) throws ResourcenotfoundException {
        User byId = userRepo.findById(userId).orElseThrow(()->new ResourcenotfoundException("User","id",userId));
        byId.setName(user.getName());
        byId.setEmail(user.getEmail());
        byId.setPassword(user.getPassword());
        byId.setAbout(user.getAbout());
        User updatedUser = userRepo.save(byId);
        return userToDto(updatedUser);


    }
    public UserDTO getUserById(int userId) throws ResourcenotfoundException {
        User byId = userRepo.findById(userId).orElseThrow(()->new ResourcenotfoundException("User","id",userId));
        return userToDto(byId);
    }
    public List<UserDTO> getAllUsers(){
        List<User> all = userRepo.findAll();
        return all.stream().map(user -> userToDto(user)).collect(Collectors.toList());
    }
    public void deleteUser(int userId) throws ResourcenotfoundException {
        User byId = userRepo.findById(userId).orElseThrow(()->new ResourcenotfoundException("User","id",userId));
        userRepo.delete(byId);
    }
    public User dtoToUser(UserDTO userDTO){
        User user = modelMapper.map(userDTO, User.class);
        //User user=new User();
        //user.setId(userDTO.getId());
        //user.setName(userDTO.getName());
        //user.setEmail(userDTO.getEmail());
        //user.setPassword(userDTO.getPassword());
        //user.setAbout(userDTO.getAbout());
        return user;
    }
    public UserDTO userToDto(User user){
        UserDTO userDto = modelMapper.map(user, UserDTO.class);
        //userDTO.setId(user.getId());
        //userDTO.setName(user.getName());
        //userDTO.setEmail(user.getEmail());
        //userDTO.setPassword(user.getPassword());
        //userDTO.setAbout(user.getAbout());
        return userDto;
    }

    // User Registration
    public UserDTO registerUser(UserDTO userDTO){
        User user = modelMapper.map(userDTO, User.class);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Role role = roleRepo.findById(502).get();
        user.getRoles().add(role);
        User save = userRepo.save(user);
        return modelMapper.map(save, UserDTO.class);


    }
}
