package com.example.StudentManagement.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.StudentManagement.Model.StudentEntity;
import com.example.StudentManagement.Repository.StudentRepository;

@Component 
public class StudentDAO {
    private final  StudentRepository repository;

    public StudentDAO(StudentRepository repository)
    {
        this.repository=repository;
    }

    public StudentEntity saveStudent(StudentEntity student)
    {
        return repository.save(student);
    }
   
    public List<StudentEntity> DisplayStudents()
    {
        return repository.findAll();
    }

    public StudentEntity getStudentById(int id)
    {
        return repository.findById(id).get();
    }
}
