package com.firstspringboot.jpa;

import com.firstspringboot.jpa.entity.Student;
import com.firstspringboot.jpa.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;

    public Student saveStudent(Student student) {

        return studentRepository.save(student);
    }
}
