package com.obnimi.ceramics.config.Exeptions.Error;

import lombok.Getter;
import org.springframework.http.HttpStatus;


@Getter
public class ApiError extends RuntimeException  {
    private HttpStatus status;

    public ApiError(HttpStatus statusCode, String message) {
        super(message);
        this.status = statusCode;
    }
}
