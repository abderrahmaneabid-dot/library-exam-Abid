package com.abdo.msemprunte1.Web;


import com.abdo.msemprunte1.Feign.EtudiantFeign;
import com.abdo.msemprunte1.Feign.Livre1Feign;
import com.abdo.msemprunte1.Module.Emprunt1;
import com.abdo.msemprunte1.Repos.Emprunt1Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class Emprunt1Controller {
    Emprunt1Repository emprunt1Repository;
    EtudiantFeign etudiantFeign;
    Livre1Feign livre1Feign;

    public Emprunt1Controller(Emprunt1Repository emprunt1Repository, EtudiantFeign etudiantFeign, Livre1Feign livre1Feign) {
        this.emprunt1Repository = emprunt1Repository;
        this.etudiantFeign = etudiantFeign;
        this.livre1Feign = livre1Feign;
    }

    @GetMapping("/Emprunts")
    public List<Emprunt1> getEmprunts() {
        List<Emprunt1> emprunts = emprunt1Repository.findAll();
        emprunts.forEach(emprunt -> {
            emprunt.setEtudiant1(etudiantFeign.getEtudiantById(emprunt.getId_etudiant1()));
            emprunt.setLivre1(livre1Feign.getLivreById(emprunt.getId_livre1()));
        });
        return emprunts;
    }

    @GetMapping("/Emprunts/{id}")
    public Emprunt1 getEmpruntById(@PathVariable Long id) {
        Emprunt1 emprunt = emprunt1Repository.findById(id).get();

            emprunt.setEtudiant1(etudiantFeign.getEtudiantById(emprunt.getId_etudiant1()));
            emprunt.setLivre1(livre1Feign.getLivreById(emprunt.getId_livre1()));
            return emprunt;
    }
}
