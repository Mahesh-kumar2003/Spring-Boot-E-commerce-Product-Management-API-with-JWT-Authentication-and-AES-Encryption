package com.example.ecommerce_project.exceptions;

import com.example.ecommerce_project.model.ServiceResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ServiceResponse> handleResourceNotFound(ResourceNotFoundException ex){
        return buildResponse(ex.getMessage(),HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UnExceptedException.class)
    public ResponseEntity<ServiceResponse> handleUnExpected(UnExceptedException ex) {
        return buildResponse(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<ServiceResponse> buildResponse(String message, HttpStatus status){
        ServiceResponse response = ServiceResponse.builder()
                .success(false)
                .response(null)
                .error(message)
                .build();

        return new ResponseEntity<>(response, status);
    }
}
