package com.seha.restApi.rest;


import com.seha.restApi.entity.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentRestController {

    //endpoint: return a list of all students
    @GetMapping("/students")
    public List<Student> getStudents(){

        var students1 = new ArrayList<Student>();
        students1.add(new Student("Edward","Newgate"));
        students1.add(new Student("Marshall","Teach"));
        students1.add(new Student("Davy","Jone"));
        students1.add(new Student("Henry","Avery"));

        return students1;
    }
}
