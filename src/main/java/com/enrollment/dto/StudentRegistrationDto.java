package com.enrollment.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record StudentRegistrationDto(@NotBlank String firstName, @NotBlank String lastName,
		@Email @NotBlank String email, @Size(min = 6) @NotBlank String password) {
	
}