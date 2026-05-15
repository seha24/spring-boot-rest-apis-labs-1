package com.seha.restApi.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class StudentControllerAdviceRestExceptionHandler {

    //exception handler for StudentNotFoundException
    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handleStudentNotFoundException(StudentNotFoundException e){

        //create studentErrorResponse (body of the response)
        StudentErrorResponse studentErrorResponse = new StudentErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                e.getMessage(),
                System.currentTimeMillis()
        );

        //return the ResponseEntity (body, status code)
        return new ResponseEntity<>(studentErrorResponse, HttpStatus.NOT_FOUND);
    }


    //exception handler for generic exceptions
    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handleException(Exception e){

        //create studentErrorResponse (body of the response)
        StudentErrorResponse studentErrorResponse = new StudentErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                e.getMessage(),
                System.currentTimeMillis()
        );

        //return the ResponseEntity (body, status code)
        return new ResponseEntity<>(studentErrorResponse, HttpStatus.BAD_REQUEST);
    }

}
