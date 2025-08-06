package com.example.demo.Controllers;

import com.example.demo.Db;
import com.example.demo.entity.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/group/students")
public class StudentController {

    // GET ALL STUDENTS
    @GetMapping
    public List<Student> getAllStudents() {
        return Db.students;
    }

    // GET STUDENTS BY GROUP ID
    @GetMapping("/{groupId}")
    public List<Student> getStudentsInGroupId(@PathVariable Integer groupId) {
        List<Student> students = new ArrayList<>();
        for (Student student : Db.students) {
            if (groupId.equals(student.getGroupId())) {
                students.add(student);
            }
        }
        return students;
    }

    // DELETE STUDENT BY ID
    @DeleteMapping("/student/{id}")
    public void deleteStudentById(@PathVariable Integer id) {
        // removeIf bilan osonroq:
        Db.students.removeIf(student -> student.getId().equals(id));
    }

    // CREATE NEW STUDENT
    @PostMapping("/post")
    public void createStudent(@RequestBody Student student) {
        student.setId(++Student.lastId); // autoincrement
        Db.students.add(student);
    }

    // UPDATE EXISTING STUDENT
    @PutMapping("/put")
    public void updateStudent(@RequestBody Student newStudent) {
        for (Student student : Db.students) {
            if (student.getId().equals(newStudent.getId())) {
                student.setLastName(newStudent.getLastName());
                student.setFirstName(newStudent.getFirstName());
                return;
            }
        }
        // student topilmasa, hech nima qilinmaydi
    }
}
