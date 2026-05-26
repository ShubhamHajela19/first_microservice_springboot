package com.firstspringboot.jpa.api;


import com.firstspringboot.jpa.StudentService;
import com.firstspringboot.jpa.entity.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class StudentApi {
    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student){

        Student student1= studentService.saveStudent(student);
        return ResponseEntity.status(201).body(student1);
    }

}
