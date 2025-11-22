package com.demo.authentication.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

//record adalah cara cepet membuat class yang isinya ada constractor, getter, setter, equals, hardcode, toString
public record SignupRequest(
        @NotBlank(message = "Name cannot be blank")
        String name,

        @Email(message = "Invalid email format")
        @NotBlank(message = "Email cannot be blank")
        String email,

        @NotBlank(message = "Password cannot be blank")
        @Size(min = 8, max = 20, message = "Password must be between 8 and 20 character")
        String password) {
}
