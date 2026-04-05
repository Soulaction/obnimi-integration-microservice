package com.obnimi.ceramics.config.Exeptions.Error;

import org.springframework.http.HttpStatus;

public class BadRequestError extends ApiError {
    public BadRequestError(String message) {
        super(HttpStatus.BAD_REQUEST, message);
    }
}
