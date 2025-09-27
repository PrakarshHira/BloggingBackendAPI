package com.example.blog_app_apis.Payloads;

import lombok.*;


@NoArgsConstructor
@Getter
@Setter

@AllArgsConstructor
public class ApiResponse {
    private String message;
    private boolean success;

}
