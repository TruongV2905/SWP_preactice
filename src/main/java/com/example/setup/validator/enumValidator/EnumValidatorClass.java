package com.example.setup.validator.enumValidator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;
import java.util.Objects;

// ?: wildcard => Enum<?> chỉ 1 enum bât kì ....
public class EnumValidatorClass implements ConstraintValidator<EnumValidator, Enum<?>> {
    private Class<? extends Enum<?>> enumClass;
    private String message;
    @Override
    public void initialize(EnumValidator constraintAnnotation) {
        this.enumClass = constraintAnnotation.enumClass();
        this.message = constraintAnnotation.message();
    }

    @Override
    public boolean isValid(Enum<?> tEnum, ConstraintValidatorContext constraintValidatorContext) {
        if (Objects.isNull(tEnum)) {
            return true;
        }
//        asList chuyển từ tập hợp chuỗi qua mảng
//        Kiểm tra xem có khớp không

        boolean isValid = Arrays.asList(enumClass.getEnumConstants()).contains(tEnum);
        if (!isValid) {
            constraintValidatorContext.disableDefaultConstraintViolation();
            constraintValidatorContext.buildConstraintViolationWithTemplate(
                    message.isEmpty() ? "Invalid value for enum " + enumClass.getSimpleName() : message
            ).addConstraintViolation();
        }
        return isValid;
    }

}
