package com.abdo.msemprunte1.Feign;

import com.abdo.msemprunte1.Entities.Etudiant1;
import com.abdo.msemprunte1.Entities.Livre1;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "ms-etudiant1")
public interface EtudiantFeign {
    @GetMapping("/etudiants1/{id}")
    Etudiant1 getEtudiantById(@PathVariable("id") Long id);

    @GetMapping("/etudiants1")
    List<Etudiant1> getAllEtudiants();
}
