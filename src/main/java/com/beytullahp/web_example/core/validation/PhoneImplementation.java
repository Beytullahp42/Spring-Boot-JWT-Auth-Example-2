package com.beytullahp.web_example.core.validation;

import com.google.i18n.phonenumbers.NumberParseException;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.Phonenumber.PhoneNumber;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PhoneImplementation implements ConstraintValidator<Phone, String> {

    @Override
    public boolean isValid(String fullPhoneNumber, ConstraintValidatorContext context) {
        // Let @NotBlank handle empty fields in the DTO, so we return true if null
        if (fullPhoneNumber == null || fullPhoneNumber.isBlank()) {
            return true;
        }

        PhoneNumberUtil phoneUtil = PhoneNumberUtil.getInstance();
        try {
            PhoneNumber parsedNumber = phoneUtil.parse(fullPhoneNumber, "ZZ");
            return phoneUtil.isValidNumber(parsedNumber);
        } catch (NumberParseException e) {
            return false;
        }
    }
}