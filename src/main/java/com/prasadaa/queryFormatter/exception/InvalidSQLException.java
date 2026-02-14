package com.prasadaa.queryFormatter.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidSQLException extends RuntimeException{
    public InvalidSQLException(String errorMessage){
        super(errorMessage);
    }
}
