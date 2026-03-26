package hei.school.td1.validator;

import hei.school.td1.Exception.BadRequestException;
import hei.school.td1.entity.Student;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class StudentValidator {

    public void validate(List<Student> students) {
        for (Student s : students) {
            if (s.getReference() == null || s.getReference().isBlank()) {
                throw new BadRequestException("La référence de l'étudiant ne peut pas être vide");
            }
            if (s.getFirstName() == null || s.getFirstName().isBlank()) {
                throw new BadRequestException("Le prénom de l'étudiant ne peut pas être vide");
            }
            if (s.getLastName() == null || s.getLastName().isBlank()) {
                throw new BadRequestException("Le nom de l'étudiant ne peut pas être vide");
            }
        }
    }
}