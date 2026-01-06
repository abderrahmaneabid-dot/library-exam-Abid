package com.abdo.mslivre1;

import com.abdo.mslivre1.Module.Livre1;
import com.abdo.mslivre1.Repos.Livre1Repository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class MsLivre1Application {

    public static void main(String[] args) {
        SpringApplication.run(MsLivre1Application.class, args);
    }
        @Bean
        CommandLineRunner init(Livre1Repository livre1Repository) {
            return args -> {
                // You can add initialization code here if needed
                Livre1 l1 = Livre1.builder()
                        .title("Book One")
                        .author("Author A")
                        .build();
                livre1Repository.save(l1);

                Livre1 l2 = Livre1.builder()
                        .title("Book Two")
                        .author("Author B")
                        .build();
                livre1Repository.save(l2);

                List<Livre1> livres = livre1Repository.findAll();
                livres.forEach(l -> {
                    System.out.println(l);
                });
            };
        }
}
