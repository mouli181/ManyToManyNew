package com.example.demo.Controller;


import com.example.demo.model.Course;
import com.example.demo.model.Student;
import com.example.demo.Repo.CourseRepository;
import com.example.demo.Repo.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api")
public class StudentCourseController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    // Add student with courses
    @PostMapping("/add-student")
    public Student addStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    @PostMapping("/add-course")
    public Course addCourse(@RequestBody Course course) {
        return courseRepository.save(course);
    }


    // Assign course to student
    @PostMapping("/assign/{studentId}/{courseId}")
    public Student assignCourseToStudent(@PathVariable Long studentId, @PathVariable Long courseId) {

        Student student = studentRepository.findById(studentId).orElseThrow();
        Course course = courseRepository.findById(courseId).orElseThrow();

        student.getCourses().add(course);

        return studentRepository.save(student);
    }

    // Get all students with courses
    @GetMapping("/students")
    public java.util.List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
