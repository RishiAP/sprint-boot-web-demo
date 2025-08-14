package com.example.web_demo.student;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StudentConfig {
    @Bean
    CommandLineRunner commandLineRunner(StudentRepository studentRepository) {
        return args->{
            Student debjyoti=new Student(
                "Debjyoti Mondal",
                "debjyotim2019@gmail.com",
                LocalDate.of(2004, Month.OCTOBER, 12)
            );
            Student dhairya=new Student(
                "Dhairya Mittal",
                "dhairyamittal@gmail.com",
                LocalDate.of(2004, Month.MAY, 13)
            );
            studentRepository.saveAll(
                List.of(debjyoti, dhairya)
            );
        };
    }
}
