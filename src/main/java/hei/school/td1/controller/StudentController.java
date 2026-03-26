package hei.school.td1.controller;

import hei.school.td1.Exception.BadRequestException;
import hei.school.td1.entity.Student;
import hei.school.td1.service.StudentService;
import hei.school.td1.validator.StudentValidator;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final StudentValidator studentValidator;


    public StudentController(StudentService studentService, StudentValidator studentValidator) {
        this.studentService = studentService;
        this.studentValidator = studentValidator;
    }

    @PostMapping
    public ResponseEntity<?> createStudents(@RequestBody List<Student> newStudents) {
        try {
            studentValidator.validate(newStudents);

            studentService.addAll(newStudents);

            List<Student> all = studentService.getAllStudents();
            StringBuilder sb = new StringBuilder();
            for (Student s : all) {
                sb.append(s.getFirstName()).append(" ").append(s.getLastName()).append(", ");
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 2); // enlever la dernière virgule
            }
            return ResponseEntity.ok()
                    .contentType(MediaType.TEXT_PLAIN)
                    .body(sb.toString());

        } catch (BadRequestException e) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .contentType(MediaType.TEXT_PLAIN)
                    .body(e.getMessage());
        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping
    public ResponseEntity<String> getStudents(@RequestHeader(value = "Accept", defaultValue = "text/plain") String accept) {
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
            return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE)
                    .contentType(MediaType.TEXT_PLAIN)
                    .body("Format non supporté.");
        }
    }
}