package com.example.demo.Controllers;

import com.example.demo.Db;
import com.example.demo.entity.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/group/students")


public class StudentController {

    @GetMapping
    public List<Student> getAllStudents() {
        return Db.students;
    }

    @GetMapping("/{groupId}")
    public List<Student> getStudentsInGroupId(@PathVariable Integer groupId) {
        List<Student> students = new ArrayList<>();
        for (Student student : Db.students) {
            if (student.getGroupId() == groupId) {
                students.add(student);
            }
        }
        return students;
    }

    @DeleteMapping("/student/{id}")
    public void deleteStudentsInGroupId(@PathVariable Integer id) {
        for (Student student : Db.students) {
            Db.students.remove(student);
            return;
        }
    }

    @PostMapping("/post")
    public void createStudent(@RequestBody Student student) {
        try {
            student.setId(++Student.lastId);
            Db.students.add(student);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @PutMapping("/put")
    public void updateStudent(@RequestBody Student newStudent) {
        Student stud=null;
        for (Student student : Db.students) {
            if (student.getId().equals(newStudent.getId())) {
                stud = student;
            }
        }
        stud.setLastName(newStudent.getLastName());
        stud.setFirstName(newStudent.getFirstName());

    }


}
