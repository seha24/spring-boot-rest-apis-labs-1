package com.seha.restApi.rest;


import com.seha.restApi.entity.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
        return students1.get(studentId);
    }


}
