package view_thymeleaf.demobaitap_thymeleaf.repository.impl;

import org.springframework.stereotype.Repository;
import view_thymeleaf.demobaitap_thymeleaf.model.entity.Student;
import view_thymeleaf.demobaitap_thymeleaf.repository.StudentReposity;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
@Repository
public class StudentRepositoryImpl implements StudentReposity {
    private List<Student> students;

    public StudentRepositoryImpl() {
        students = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            students.add(new Student(1,"Nguyễn Văn Cường",true,sdf.parse("15/10/2000"),"Phố Nối - Hưng Yên","CNTT3",5000000D));
            students.add(new Student(2,"Trần Văn Bách",true,sdf.parse("22/03/2001"),"Phổ Yên - Thái Nguyên","CNTT3",0D));
            students.add(new Student(3,"Lê Ngọc Lan",false,sdf.parse("28/12/2000"),"Nam Trực - Ninh Bình","CNTT3",3000000D));
            students.add(new Student(4,"Trương Thuý Hằng",false,sdf.parse("10/10/1999"),"Yên Thuỷ - Phú Thọ","CNTT3",2000000D));
            students.add(new Student(5,"Bùi Tiến Mạnh",true,sdf.parse("30/07/2001"),"Nho Quan - Ninh Bình","CNTT3",0D));
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public List<Student> findAll() {
        return students;
    }

    @Override
    public Student findById(int id) {
        return students.stream().filter(s->s.getStuId()==id).findFirst().orElse(null);
    }
}
