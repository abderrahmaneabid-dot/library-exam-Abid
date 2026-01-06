package com.abdo.msetudiant1;

import com.abdo.msetudiant1.Module.Etudiant1;
import com.abdo.msetudiant1.Repos.Etudiant1Repository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MsEtudiant1Application {

    public static void main(String[] args) {
        SpringApplication.run(MsEtudiant1Application.class, args);
    }
    @Bean
    CommandLineRunner init(Etudiant1Repository etudiant1Repository) {
        return args -> {
            // You can add initialization code here if needed
            Etudiant1 e1 = Etudiant1.builder()
                    .nom("Etudiant One")
                    .email("a@gmail.com")
                    .build();
            etudiant1Repository.save(e1);
            Etudiant1 e2 = Etudiant1.builder()
                    .nom("Etudiant Two")
                    .email("two@gmail.com")
                    .build();
            etudiant1Repository.save(e2);

            etudiant1Repository.findAll().forEach(e -> {
                System.out.println(e);
            });
        };

}}
