package view_thymeleaf.demobaitap_thymeleaf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import view_thymeleaf.demobaitap_thymeleaf.service.StudentService;

@Controller
@RequestMapping({"/","/students"})
public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public String home(Model model){
        model.addAttribute("listStudents",studentService.getStudents());
        return "list-students";
    }

    @GetMapping("/detail")
    public String detail(@RequestParam("id")Integer id, Model model){
        model.addAttribute("student",studentService.getStudentById(id));
        return  "student-detail";
    }
}
