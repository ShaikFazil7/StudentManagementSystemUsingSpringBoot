package com.example.StudentManagement.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.StudentManagement.Model.StudentEntity;
import com.example.StudentManagement.Service.StudentService;

@RestController 
public class StudentController {

    public StudentService service;

    public StudentController(StudentService service)
    {
        this.service=service;
    }

    @PostMapping("/add")
    public StudentEntity addStud(@RequestBody StudentEntity student)
    {
        return service.addStudent(student);
    }

    @GetMapping("/display")
    public List<StudentEntity>DisplayStd()
    {
        return service.DisplayStud();
    }

    @GetMapping("/getStud/{id}")
    public StudentEntity getStudId(@PathVariable int id)
    {
        return service.getStudById(id);
    }
    
}
