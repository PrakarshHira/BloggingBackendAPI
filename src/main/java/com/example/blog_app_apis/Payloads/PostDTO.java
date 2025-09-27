package com.example.blog_app_apis.Payloads;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PostDTO {
    private Integer postId;
    private String title;
    private String content;
    private String imageName;
    private String addedDate;
    private CategoryDTO category;
    private UserDTO user;
    private Set<CommentDTO> comments=new HashSet<>();

}
