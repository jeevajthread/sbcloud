/*
 * package com.jthread.sbdemo.advice; import
 * org.springframework.http.HttpStatus; import
 * org.springframework.http.ResponseEntity; import
 * org.springframework.web.bind.annotation.ControllerAdvice; import
 * org.springframework.web.bind.annotation.ExceptionHandler;
 * 
 * 
 * import com.jthread.sbdemo.exception.ResourceNotFoundException;
 * 
 * import java.util.HashMap; import java.util.Map;
 * 
 * @ControllerAdvice public class GlobalExceptionHandler {
 * 
 * @ExceptionHandler(ResourceNotFoundException.class) public
 * ResponseEntity<Map<String, Object>>
 * handleResourceNotFoundException(ResourceNotFoundException ex) { Map<String,
 * Object> response = new HashMap<>(); response.put("status",
 * HttpStatus.NOT_FOUND.value()); response.put("message", ex.getMessage());
 * return new ResponseEntity<>(response, HttpStatus.NOT_FOUND); }}
 */