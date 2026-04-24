package com.example.resumeapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ResumeController {

    @GetMapping("/")
    public String showResume() {

        return "<html>" +
                "<head><title>My Resume</title></head>" +
                "<body style='font-family: Arial; padding: 20px;'>" +

                "<h1>Shanya</h1>" +
                "<p>I am a BCA student interested in UI/UX and creative tech...</p>" +


                "<h2>Skills</h2>" +
                "<ul>" +
                "<li>Java</li>" +
                "<li>C++</li>" +
                "<li>UI/UX Design</li>" +
                "<li>HTML & CSS</li>" +
                "</ul>" +

                "<h2>Projects</h2>" +
                "<ul>" +
                "<li>Resume Web App (Spring Boot)</li>" +
                "<li>UI/UX Case Study</li>" +
                "</ul>" +

                "<h2>Education</h2>" +
                "<p>Bachelors of computer applications at Christ University Pune,Lavasa </p>" +

                "<h2>Contact</h2>" +
                "<p><b>Email:</b> shanya.srivastava31@email.com</p>" +
                "<p>LinkedIn: https://www.linkedin.com/in/shanya-s-516132318?utm_source=share&utm_campaign=share_via&utm_content=profile&utm_medium=ios_app</p>" +
                "<p>GitHub: https://github.com/shaanya31</p>" +

                "</body></html>";
    }
}