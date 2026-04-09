package view_thymeleaf.demobaitap_thymeleaf.repository;

import view_thymeleaf.demobaitap_thymeleaf.model.entity.Student;

import java.util.List;

public interface StudentReposity {
    List<Student> findAll();
    Student findById(int id);
}
