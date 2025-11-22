package com.demo.authentication.response;

public record LoginResponse(
        String token,
        String email
) {
}
