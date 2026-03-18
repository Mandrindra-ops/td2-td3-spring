package hei.school.td1.controller;

import hei.school.td1.entity.Student;
import hei.school.td1.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.doAnswer;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = {WelcomeController.class, StudentController.class})
public class StudentWelcomeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentService studentService;

    private List<Student> students;

    @BeforeEach
    public void setup() {
        students = new ArrayList<>();
        students.add(new Student("R1", "Jean", "Dupont", 20));
        // Par défaut, le service retourne la liste courante
        given(studentService.getAllStudents()).willReturn(students);
    }

    @Test
    public void welcomeMissingNameShouldReturn400() throws Exception {
        mockMvc.perform(get("/welcome"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Paramètre 'name' manquant ou invalide."));
    }

    @Test
    public void welcomeWithNameShouldReturn200() throws Exception {
        mockMvc.perform(get("/welcome?name=Alice"))
                .andExpect(status().isOk())
                .andExpect(content().string("Welcome Alice"));
    }

    @Test
    public void getStudentsMissingAcceptShouldReturn400() throws Exception {
        mockMvc.perform(get("/students"))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void getStudentsTextPlainShouldReturn200() throws Exception {
        given(studentService.getAllStudents()).willReturn(Arrays.asList(new Student("R1","Jean","Dupont",20)));
        mockMvc.perform(get("/students").header("Accept", "text/plain"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.TEXT_PLAIN));
    }

    @Test
    public void getStudentsJsonShouldReturn200() throws Exception {
        given(studentService.getAllStudents()).willReturn(Arrays.asList(new Student("R1","Jean","Dupont",20)));
        mockMvc.perform(get("/students").header("Accept", "application/json"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON));
    }

    @Test
    public void postStudentsShouldReturn201() throws Exception {
        // Simuler l'ajout : doAnswer pour modifier le comportement du service mock
        doAnswer(invocation -> {
            List<Student> arg = invocation.getArgument(0);
            students.addAll(arg);
            given(studentService.getAllStudents()).willReturn(students);
            return null;
        }).when(studentService).addAll(anyList());

        String payload = "[ { \"reference\": \"R2\", \"firstName\": \"Alice\", \"lastName\": \"Dupond\", \"age\": 22 } ]";

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isCreated())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON));
    }
}

