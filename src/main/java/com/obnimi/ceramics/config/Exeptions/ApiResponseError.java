package com.obnimi.ceramics.config.Exeptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;


@Getter
public class ApiResponseError {
    private HttpStatus statusCode;
    private String message;
    private Object detail;

    public ApiResponseError(HttpStatus statusCode, String message, Object detail) {
        this.statusCode = statusCode;
        this.message = message;
        this.detail = detail;
    }
}
