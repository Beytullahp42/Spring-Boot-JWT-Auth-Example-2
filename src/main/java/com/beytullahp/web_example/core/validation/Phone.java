package com.beytullahp.web_example.core.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PhoneImplementation.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Phone {

    String message() default "Invalid international phone number";

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}