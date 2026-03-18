package hei.school.td1.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @GetMapping("/welcome")
    public ResponseEntity<String> welcome(@RequestParam(name = "name", required = false) String name) {
        // Si le paramètre n'est pas fourni correctement, retourner 400
        if (name == null || name.trim().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .contentType(MediaType.TEXT_PLAIN)
                    .body("Paramètre 'name' manquant ou invalide.");
        }

        // Sinon comportement normal : 200 OK
        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body("Welcome " + name);
    }
}

