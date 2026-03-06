package com.klh.demo.handler;

import com.klh.demo.exception.ErrorResponse;
import com.klh.demo.exception.StudentNotFoundException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

   @ExceptionHandler(StudentNotFoundException.class)
   public ResponseEntity<ErrorResponse> handleStudentNotFound(StudentNotFoundException ex) {

       ErrorResponse error = new ErrorResponse(
               LocalDateTime.now(),
               ex.getMessage(),
               HttpStatus.NOT_FOUND.value()
       );

       return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
   }

   @ExceptionHandler(IllegalArgumentException.class)
   public ResponseEntity<ErrorResponse> handleInvalidInput(IllegalArgumentException ex) {

       ErrorResponse error = new ErrorResponse(
               LocalDateTime.now(),
               "Invalid input format. Please enter numeric ID.",
               HttpStatus.BAD_REQUEST.value()
       );

       return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
   }
}