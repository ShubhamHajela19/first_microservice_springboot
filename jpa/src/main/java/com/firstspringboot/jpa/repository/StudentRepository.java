package com.firstspringboot.jpa.repository;

import com.firstspringboot.jpa.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
public interface StudentRepository extends JpaRepository<Student,Long> {
}
