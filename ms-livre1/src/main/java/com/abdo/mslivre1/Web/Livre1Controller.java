package com.abdo.mslivre1.Web;


import com.abdo.mslivre1.Module.Livre1;
import com.abdo.mslivre1.Repos.Livre1Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class Livre1Controller {
    private Livre1Repository livre1Repository;

    public Livre1Controller(Livre1Repository livre1Repository) {
        this.livre1Repository = livre1Repository;
    }

    @GetMapping("/livres" )
    public List<Livre1> findAll() {
        return livre1Repository.findAll();
    }

    @GetMapping("/livres/{id}" )
    public Livre1 findById(@PathVariable Long id) {
        return livre1Repository.findById(id).get();
    }
}
