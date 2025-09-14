package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HelloController
{
    private final StudentRepository studentRepository;

    @GetMapping("/hello")
    public String sayHello()
    {
        return "Hello, World!";
    }


    //Constructor Injection: This is a core Spring concept. Instead of us creating a StudentRepository with new,
    // we tell Spring to "inject" or provide the instance it has already created for us through the
    // controller's constructor. This is called Dependency Injection.
    public HelloController(StudentRepository studentRepository)
    {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        // (3) Using the repository
        return studentRepository.findAll();
    }

    @PostMapping("students")
    public Student saveStudents(@RequestBody Student student)
    {
        return studentRepository.save(student);
    }
}
