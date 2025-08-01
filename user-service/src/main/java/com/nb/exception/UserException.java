package com.nb.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;

public class UserException extends Exception {

    public UserException(String message) {
        super(message); // Pass the message to the superclass constructor
    }
}
