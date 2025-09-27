package com.example.blog_app_apis.Payloads;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;
import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
public class UserDTO {
    private int id;
    @NotEmpty(message = "name should not be empty")
    private String name;
    @Email(message = "you have not entered valid email")
    @NotEmpty
    private String email;
    @NotEmpty
    @Size(min = 3, max = 10, message = "password must be min of 3 chars and max of 10 chars")
    private String password;
    @NotEmpty
    @Size(min = 3, max = 100, message = "about must be min of 3 chars and max of 100 chars")
    private String about;
    private Set<RoleDTO> roles=new HashSet<>();
}
