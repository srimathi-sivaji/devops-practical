package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // Default home page
    @GetMapping("/")
    public String home() {
        return """
                <h2>Bus Ticket Booking - Login</h2>
                <form method='post' action='/login'>
                    Username: <input type='text' name='username'/><br/><br/>
                    Password: <input type='password' name='password'/><br/><br/>
                    <input type='submit' value='Login'/>
                </form>
               """;
    }

    // Login handler
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {

        // Dummy validation (replace with DB later)
        if ("admin".equals(username) && "1234".equals(password)) {
            return "<h3>Login Successful! Welcome " + username + "</h3>";
        } else {
            return "<h3 style='color:red;'>Invalid credentials</h3>"
                 + "<a href='/'>Try again</a>";
        }
    }
}