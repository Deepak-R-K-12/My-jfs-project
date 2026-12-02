package com.common.exception;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.common.ErrorResponse;
import com.common.exception.*;

@RestControllerAdvice 


public class GlobalExceptionHandler {
 
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException){
        return buildError(HttpStatus.NOT_FOUND,error:"Resource not found",ex.getMessage());
    }

    @ExceptionHandler (EmailDuplicateException.class)
    public ResponseEntity<ErrorResponse> handleEmailDuplicate


    @ExceptionHandler(Exception.classg)
    private ResponseEntity<ErrorResponse>buildError(HttpStatus status,String error,String message,String Map<String, String>validation){
        ErrorResponse errorResponse = new ErrorResponse(
        LocalDateTime.now(),
        status.value(),
        error,
        message,
        validationErrors);
        return 
    }

}
