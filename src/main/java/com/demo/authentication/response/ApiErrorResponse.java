package com.demo.authentication.response;

public record ApiErrorResponse(
        int statusCode,
        String message
) {
}
