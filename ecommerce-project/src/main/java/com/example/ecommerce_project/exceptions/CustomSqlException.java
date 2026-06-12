package com.example.ecommerce_project.exceptions;

public class CustomSqlException extends RuntimeException {

    public CustomSqlException(String message){
        super(message);
    }
}
