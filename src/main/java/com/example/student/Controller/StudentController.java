package com.example.student.Controller;

import com.example.student.StudentApplication;
import com.example.student.entity.Student;
import com.example.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    StudentRepository repo;

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        List<Student> students =repo.findAll();
        return students;
    }
    @GetMapping("/students/{id}")
    public Student getStudent(@PathVariable int id){
       Student student= repo.findById(id).get();
        return student;
    }
    @PostMapping("/students")
    public Student createStudent(@RequestBody Student student){
       return repo.save(student);
    }
    @PutMapping("/students/update/{id}")
    public Student updateStudent(@PathVariable int id ,@RequestBody Student updatedstudent){
       Student student= repo.findById(id)
                       .orElseThrow(() -> new RuntimeException("Student not found"));

       student.setName(updatedstudent.getName());
       student.setPercentage(updatedstudent.getPercentage());
       student.setBranch(updatedstudent.getBranch());
       repo.save(student);
       return student;

    }
@DeleteMapping("/students/delete/{id}")
    public void  removeStudent(@PathVariable int id ){
        Student student= repo.findById(id).get();
        repo.delete(student);
    }

}

