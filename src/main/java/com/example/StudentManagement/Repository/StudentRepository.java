package com.example.StudentManagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.StudentManagement.Model.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity, Integer>{
    
}
