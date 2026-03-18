package hei.school.td1.controller;

import hei.school.td1.entity.Student;
import hei.school.td1.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")  // Base commune pour tous les endpoints de ce contrôleur
public class StudentController {

    private final StudentService studentService;

    // Injection par constructeur (recommandée)
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Endpoint POST /students
    @PostMapping
    public ResponseEntity<String> createStudents(@RequestBody List<Student> newStudents) {
        studentService.addAll(newStudents);
        // Retourner la liste des noms des étudiants enregistrés (y compris les anciens)
        List<Student> all = studentService.getAllStudents();
        StringBuilder sb = new StringBuilder();
        for (Student s : all) {
            sb.append(s.getFirstName()).append(" ").append(s.getLastName()).append(", ");
        }
        // Enlever la dernière virgule
        if (sb.length() > 0) sb.setLength(sb.length() - 2);
        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body(sb.toString());
    }

    // Endpoint GET /students (avec en-tête Accept)
    @GetMapping
    public ResponseEntity<String> getStudents(@RequestHeader(value = "Accept", defaultValue = "text/plain") String accept) {
        // Accepter les cas où Accept contient des paramètres (ex: "text/plain; charset=utf-8")
        if (accept != null && accept.toLowerCase().contains("text/plain")) {
            List<Student> all = studentService.getAllStudents();
            StringBuilder sb = new StringBuilder();
            for (Student s : all) {
                sb.append(s.getFirstName()).append(" ").append(s.getLastName()).append("\n");
            }
            return ResponseEntity.ok()
                    .contentType(MediaType.TEXT_PLAIN)
                    .body(sb.toString());
        } else {
            // Format non supporté -> 406 Not Acceptable
            return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE)
                    .contentType(MediaType.TEXT_PLAIN)
                    .body("Format non supporté.");
        }
    }
}