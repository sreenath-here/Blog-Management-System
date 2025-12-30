package com.project.validations;

import java.util.regex.Pattern;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class UserNameValidator implements ConstraintValidator<UserName, String>{
	
//	Between 5 and 20 characters long.
//	Allowed characters: alphanumeric (a-zA-Z0-9), underscore (_), hyphen (-), and dot (.).
//	Must start and end with an alphanumeric character.
//	Cannot have consecutive special characters (e.g., user..name). 
	private static final Pattern USERNAME_PATTERN = Pattern.compile("^[a-zA-Z0-9]([._-]?[a-zA-Z0-9]){4,19}$");

	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
		if(USERNAME_PATTERN.matcher(value).matches())
		{
			return true;
		}
		return false;
	}

}
