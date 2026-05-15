package com.seha.restApi.rest;


import com.seha.restApi.entity.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentRestController {

    private List<Student> students1;

    //this method runs only once, after the StudentRestController obj is constructed
    @PostConstruct
    public void loadData(){
        this.students1 = new ArrayList<Student>();
        students1.add(new Student("Edward","Newgate"));
        students1.add(new Student("Marshall","Teach"));
        students1.add(new Student("Davy","Jones"));
        students1.add(new Student("Henry","Avery"));
    }

    //endpoint: return a list of all students
    @GetMapping("/students")
    public List<Student> getStudents(){
        return students1;
    }

    //endpoint: retrieve a single student
    @GetMapping("/students/{studentId}")
    public Student getStudent(@PathVariable int studentId){

        //check if index is inclusive
        if ((studentId >= students1.size()) || studentId < 0){
            throw new StudentNotFoundException("student with id " + studentId + " is not found!");
        }

        return students1.get(studentId);
    }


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
