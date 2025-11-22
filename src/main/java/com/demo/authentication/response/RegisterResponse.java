package com.demo.authentication.response;

public record RegisterResponse(
        String token,
        String email
) {
}
