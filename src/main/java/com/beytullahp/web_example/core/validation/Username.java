package com.beytullahp.web_example.core.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = UsernameImplementation.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Username {

    // The default message if they fail the regex
    String message() default "Username must be 3-20 characters, contain at least one letter, and only use letters, numbers, or (_ - .)";

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}