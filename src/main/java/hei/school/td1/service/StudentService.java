package hei.school.td1.service;

import hei.school.td1.entity.Student;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private final List<Student> students = new ArrayList<>();


    public void addAll(List<Student> newStudents) {
        students.addAll(newStudents);
    }


    public List<Student> getAllStudents() {
        return students;
    }

    // Pour l'instant, on n'a pas besoin de plus
}