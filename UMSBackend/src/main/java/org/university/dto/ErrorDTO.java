package org.university.dto;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
 
import org.springframework.validation.FieldError;
 
public class ErrorDTO {
	private String message;
	private LocalDateTime timeStamp;
	private Map<String, String> errors;
	public ErrorDTO() {
		super();
	}
	public ErrorDTO(String message, LocalDateTime timeStamp) {
		super();
		this.message = message;
		this.timeStamp = timeStamp;
	}
	public ErrorDTO(LocalDateTime timeStamp, Map<String, String> errors) {
		super();
		this.timeStamp = timeStamp;
		this.errors = errors;
	}
 
	public Map<String, String> getErrors() {
		return errors;
	}
 
	public void setErrors(Map<String, String> errors) {
		this.errors = errors;
	}
 
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public LocalDateTime getTimeStamp() {
		return timeStamp;
	}
	public void setTimeStamp(LocalDateTime timeStamp) {
		this.timeStamp = timeStamp;
	}


 
}