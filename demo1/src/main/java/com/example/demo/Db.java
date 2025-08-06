package com.example.demo;


import com.example.demo.entity.Group;
import com.example.demo.entity.Student;
import lombok.Data;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;


public class Db {
    public static List<Group> groups = new ArrayList<>();
    public static List<Student> students = new ArrayList<>();


    public static void generate() {
        Group group = new Group(1, "G66");
        Group group1 = new Group(2, "G88");
        Student student = new Student(
                1,
                1,
                "Akmal",
                "Hakimov"
        );
        Student student1 = new Student(
                2,
                1,
                "Aziz",
                "Ahadov"
        );
        Student student2 = new Student(
                3,
                2,
                "Akmal",
                "Axtamov"
        );
        Student student3 = new Student(
                4,
                1,
                "Shamshod",
                "Islomov"
        );
        Student student4 = new Student(
                5,
                2,
                "Akmal",
                "Jamilov"
        );
        Group.lastId = 2;
        Student.lastId = 4;
        groups.addAll(List.of(group, group1));
        students.addAll(List.of(student, student1, student2, student3, student4));

    }


}
