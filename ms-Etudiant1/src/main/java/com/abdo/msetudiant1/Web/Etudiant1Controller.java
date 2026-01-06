package com.abdo.msetudiant1.Web;

import com.abdo.msetudiant1.Module.Etudiant1;
import com.abdo.msetudiant1.Repos.Etudiant1Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class Etudiant1Controller {
    Etudiant1Repository repo;
    public Etudiant1Controller(Etudiant1Repository repo) {
        this.repo = repo;
    }


    @GetMapping("/etudiants1")
    public List<Etudiant1> findAll() {
        return repo.findAll();
    }

    @GetMapping("/etudiants1/{id}" )
    public Etudiant1 findById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }
}
