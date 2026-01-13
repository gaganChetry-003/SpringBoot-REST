package com.example.demo.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;


@RestControllerAdvice
public class GlobalExceptionHandler {
 
    @ExceptionHandler(DuplicateExceptionHandler.class)
    public ResponseEntity<ErrorResponse>DuplicateEntryExceptionHandler(DuplicateExceptionHandler dpex,WebRequest webRequest)
    {

        System.out.println("Hit the gloabal exceptional handler");
        ErrorResponse errorResponse = new ErrorResponse(
            HttpStatus.CONFLICT.value(),
            "Conflict",
            dpex.getMessage()
    );
        return new ResponseEntity<>(errorResponse,HttpStatus.CONFLICT);
    }
    
}
