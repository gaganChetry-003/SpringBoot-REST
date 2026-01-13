package com.example.demo.exceptions;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ErrorResponse {

    private int statusCode;
    private String error;
    private String message;

    public ErrorResponse(int status,String error,String message)
    {
        this.statusCode=status;
        this.error=error;
        this.message=message;
    }
    
}
