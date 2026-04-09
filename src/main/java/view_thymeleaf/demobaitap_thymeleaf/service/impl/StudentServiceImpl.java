package view_thymeleaf.demobaitap_thymeleaf.service.impl;

import org.springframework.stereotype.Service;
import view_thymeleaf.demobaitap_thymeleaf.model.entity.Student;
import view_thymeleaf.demobaitap_thymeleaf.repository.StudentReposity;
import view_thymeleaf.demobaitap_thymeleaf.service.StudentService;

import java.util.List;
@Service
public class StudentServiceImpl implements StudentService {
    private StudentReposity studentReposity;

    public  StudentServiceImpl(StudentReposity studentReposity) {
        this.studentReposity = studentReposity;
    }

    @Override
    public Student getStudentById(int id) {
        return studentReposity.findById(id);
    }

    @Override
    public List<Student> getStudents() {
        return studentReposity.findAll();
    }
}
