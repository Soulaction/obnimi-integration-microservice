package com.obnimi.ceramics.config.Exeptions.Error;

import org.springframework.http.HttpStatus;

public class NotFoundResponseError extends ApiError {
    public NotFoundResponseError(String message) {
        super(HttpStatus.NOT_FOUND, message);
    }
}
