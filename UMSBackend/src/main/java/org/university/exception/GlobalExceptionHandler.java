package org.university.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.university.dto.ErrorDTO;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	public ResponseEntity<ApiError> handleNotFound(ResourceNotFoundException ex,HttpServletRequest request){
		ApiError error=new ApiError(HttpStatus.NOT_FOUND.value(),
				"NOT_FOUND",ex.getMessage(),request.getRequestURI());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
		
	}
	
	@ExceptionHandler(DuplicateResourceException.class)
	public ResponseEntity<ApiError>handleDuplicate(DuplicateResourceException ex,HttpServletRequest request){
		
		ApiError error=new ApiError(HttpStatus.CONFLICT.value(),
				"DUPLICATE_RESOURCE",ex.getMessage(),request.getRequestURI());
		return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
		
	}
	
	
	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<ApiError>handleBadRequest(BadRequestException ex,HttpServletRequest request){
		
		ApiError error=new ApiError(HttpStatus.BAD_REQUEST.value(),
				"BAD_REQUEST",ex.getMessage(),request.getRequestURI());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
		
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError>handleError(Exception ex,HttpServletRequest request){
		
		ApiError error=new ApiError(HttpStatus.INTERNAL_SERVER_ERROR.value(),
				"INTERNAL_SERVER_ERROR","Something Went Wrong",request.getRequestURI());
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
		
	}
	
	
	@ExceptionHandler
	public ResponseEntity<ErrorDTO> handleValidationException(ValidationException ex){
		ErrorDTO errorDTO=new ErrorDTO();
		Map<String, String> errorsMap=new HashMap<>();
		for(FieldError ferr:ex.getErrors()) {
			errorsMap.put(ferr.getField(), ferr.getDefaultMessage());
		}
		errorDTO.setTimeStamp(LocalDateTime.now());
		errorDTO.setErrors(errorsMap);
		return new ResponseEntity<ErrorDTO>(errorDTO,HttpStatus.BAD_REQUEST);
 
	}
	

}
