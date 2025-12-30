package com.project.validations;

import java.util.regex.Pattern;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordValidator implements ConstraintValidator<Password, String> {

//	(?=.*[a-z]) → at least one lowercase
//	(?=.*[A-Z]) → at least one uppercase
//	(?=.*\\d)   → at least one digit
//	(?=.*[@$!%*?&]) → at least one special char from the set @$!%*?&
//	(?=\\S+$)   → no whitespace anywhere
//	[A-Za-z\\d@$!%*?&]{8,20} → total length between 8 and 20, only allowed characters
	private static final Pattern PASSWORD_PATTERN = Pattern
			.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])(?=\\S+$)[A-Za-z\\d@$!%*?&]{8,20}$");

	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
		
		if(value!=null && PASSWORD_PATTERN.matcher(value).matches())
		{
			return true;
		}
		return false;
	}

}
