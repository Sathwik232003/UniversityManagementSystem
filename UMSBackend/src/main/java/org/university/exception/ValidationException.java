package org.university.exception;


import java.util.List;
 
import org.springframework.validation.FieldError;
 
public class ValidationException extends RuntimeException{
 
	

	private List<FieldError> errors;


	public ValidationException() {

		super();

	}
 
	public ValidationException(String message) {

		super(message);

	}

	public ValidationException(List<FieldError> errors) {

		this.errors=errors;

	}
 
	public List<FieldError> getErrors() {

		return errors;

	}
 
	public void setErrors(List<FieldError> errors) {

		this.errors = errors;

	}


 
}

 