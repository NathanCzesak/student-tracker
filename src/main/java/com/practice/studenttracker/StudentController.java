package com.practice.studenttracker;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.ArrayList;

@RestController
@RequestMapping("/students")
public class StudentController {

    private List<Student> studentList = new ArrayList<>();

    @GetMapping
    public List<Student> getStudentList() {
        return studentList;
    }

    @PostMapping
    public void addStudent(@RequestBody Student student) {
        studentList.add(student);
    }

    @DeleteMapping("/{name}")
    public void removeStudent(@RequestBody Student student) {
        studentList.removeIf(s -> s.getName().equals(student.getName()));
    }

}
