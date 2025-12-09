package com.example.User.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;


@ResponseStatus(HttpStatus.CONFLICT)
public class EmailExists extends RuntimeException {
    public EmailExists(String message){
        super(message);
    }
}
