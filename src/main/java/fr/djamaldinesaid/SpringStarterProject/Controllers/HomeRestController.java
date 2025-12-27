package fr.djamaldinesaid.SpringStarterProject.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeRestController {
    @GetMapping("/")
    public String index(){
        return "Welcome to Spring Boot";
    }
}
