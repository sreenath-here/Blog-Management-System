package com.project.validations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD})
@Documented
@Constraint(validatedBy = PasswordValidator.class)
public @interface Password {
	
	String message() default "Password doesn't meet required conditions";
	Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

}
