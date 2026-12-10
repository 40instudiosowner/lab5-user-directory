package ru.bmstu.app.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateUserDTO(
    @NotBlank @Size(max = 60) String firstname,
    @NotBlank @Size(max = 60) String lastname,
    @NotBlank @Pattern(regexp = "[A-Za-z0-9_.-]{3,32}") String username,
    @NotBlank @Email @Size(max = 254) String email,
    @Size(max = 300) String bio,
    @NotBlank @Size(min = 8, max = 72) String password
) {}
