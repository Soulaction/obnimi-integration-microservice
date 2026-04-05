package com.obnimi.ceramics.config.Exeptions.Error;

import org.springframework.http.HttpStatus;

public class ConflictResponseError extends ApiError {
    public ConflictResponseError(String message) {
        super(HttpStatus.CONFLICT, message);
    }
}
