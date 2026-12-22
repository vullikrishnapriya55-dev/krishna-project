package com.example.deptmgmtsystem.Exception;

import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

//import static jdk.internal.org.jline.utils.Log.error;

@RestControllerAdvice
public class GlobalExceptionHandler {
   @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<String>handleEmployeeNotFound(EmployeeNotFoundException ex){
       return new ResponseEntity<String>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(deptNotFoundException.class)
    public ResponseEntity<String>handledeptNotFound(deptNotFoundException ex){
        return new ResponseEntity<String>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(DuplicateEmailException.class)
    public ResponseEntity<String>handleDuplicateEmail(DuplicateEmailException ex){
        return new ResponseEntity<String>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<String> handleValidation(ConstraintViolationException ex) {

        return new ResponseEntity<>(
                "First name and Last name are required",
                HttpStatus.BAD_REQUEST
        );
    }

        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<String> handleMethodArgumentNotValid(
                MethodArgumentNotValidException ex) {

            return new ResponseEntity<>(
                    "Please enter valid employee details",
                    HttpStatus.BAD_REQUEST
            );
        }
    }




