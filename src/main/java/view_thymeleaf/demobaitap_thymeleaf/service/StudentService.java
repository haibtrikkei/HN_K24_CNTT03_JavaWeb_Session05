package view_thymeleaf.demobaitap_thymeleaf.service;

import view_thymeleaf.demobaitap_thymeleaf.model.entity.Student;

import java.util.List;

public interface StudentService {
    List<Student> getStudents();
    Student getStudentById(int id);
}
