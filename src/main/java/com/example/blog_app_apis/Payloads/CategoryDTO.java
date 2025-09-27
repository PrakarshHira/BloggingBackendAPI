package com.example.blog_app_apis.Payloads;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDTO {
    private Integer Id;
    @NotBlank
    @Size(min = 4, message = "Category title must be at least 4 characters long")
    private String categoryTitle;
    @NotBlank
    @Size(min = 10, message = "Category description must be at least 10 characters long")
    private String categoryDescription;
}
