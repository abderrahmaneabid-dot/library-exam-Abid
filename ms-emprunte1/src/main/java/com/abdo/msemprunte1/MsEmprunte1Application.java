package com.abdo.msemprunte1;

import com.abdo.msemprunte1.Entities.Etudiant1;
import com.abdo.msemprunte1.Entities.Livre1;
import com.abdo.msemprunte1.Feign.EtudiantFeign;
import com.abdo.msemprunte1.Feign.Livre1Feign;
import com.abdo.msemprunte1.Module.Emprunt1;
import com.abdo.msemprunte1.Repos.Emprunt1Repository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
@EnableFeignClients
public class MsEmprunte1Application {

    public static void main(String[] args) {
        SpringApplication.run(MsEmprunte1Application.class, args);
    }
    @Bean
    CommandLineRunner start(Emprunt1Repository emprunt1Repository , EtudiantFeign etudiantFeign , Livre1Feign livre1Feign) {

        return args -> {
            System.out.println("Microservice Emprunte1 démarré...");

            List<Etudiant1> etudiants = etudiantFeign.getAllEtudiants();
            List<Livre1> livres = livre1Feign.getAllLivres();

            etudiants.forEach(etudiant1 -> {
                livres.forEach(livre1 -> {
                    Emprunt1 emprunt1 = Emprunt1.builder()
                            .id_etudiant1(etudiant1.getId_etudiant())
                            .id_livre1(livre1.getId_livre())
                            .dateEmprunt1(LocalDate.of(2024, 6, 1))
                            .dateRetour1(LocalDate.of(2024, 6, 2))
                            .build();
                    emprunt1Repository.save(emprunt1);
                });
            });

            List<Emprunt1> emprunts = emprunt1Repository.findAll();
            emprunts.forEach(emprunt1 -> {
                System.out.println(emprunt1);
            });
        };
    }

}
