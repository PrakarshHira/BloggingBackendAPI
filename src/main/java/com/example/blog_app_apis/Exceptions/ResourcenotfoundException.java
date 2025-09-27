package com.example.blog_app_apis.Exceptions;

public class ResourcenotfoundException extends Exception{
    private String resourceName;
    private String fieldName;
    private long fieldValue;
    public ResourcenotfoundException(String resourceName, String fieldName, long fieldValue) {
        super(String.format("%s not found with %s : %s", resourceName, fieldName, fieldValue));
        this.resourceName = resourceName;
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
    }

}
