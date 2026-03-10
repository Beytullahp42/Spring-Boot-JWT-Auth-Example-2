package com.beytullahp.web_example.core.exceptions;

import lombok.Getter;

@Getter
public class FieldAlreadyInUseException extends RuntimeException {
    private final String field;

    public FieldAlreadyInUseException(String field, String message) {
        super(message);
        this.field = field;
    }
}
