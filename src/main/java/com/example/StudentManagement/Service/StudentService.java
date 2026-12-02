package com.example.StudentManagement.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.StudentManagement.DAO.StudentDAO;
import com.example.StudentManagement.Model.StudentEntity;

@Service 
public class StudentService {
    public final StudentDAO dao;

    public StudentService(StudentDAO dao)
    {
        this.dao = dao ;
    }

   public StudentEntity addStudent(StudentEntity student)
   {
        return dao.saveStudent(student);
   }
    
   public List<StudentEntity> DisplayStud()
   {
    return dao.DisplayStudents();
   }

   public StudentEntity getStudById(int id)
   {
    return dao.getStudentById(id);
   }
}
