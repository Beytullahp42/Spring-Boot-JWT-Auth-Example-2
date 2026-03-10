package com.beytullahp.web_example.core.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class UsernameImplementation implements ConstraintValidator<Username, String> {
    private static final String USERNAME_PATTERN = "^(?!\\.)(?=.*[a-zA-Z])[a-zA-Z0-9_.-]{3,20}$";

    @Override
    public boolean isValid(String username, ConstraintValidatorContext context) {
        if (username == null || username.isBlank()) {
            return true;
        }
        return username.matches(USERNAME_PATTERN);
    }
}