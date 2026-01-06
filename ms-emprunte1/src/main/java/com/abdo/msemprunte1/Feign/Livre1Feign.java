package com.abdo.msemprunte1.Feign;

import com.abdo.msemprunte1.Entities.Livre1;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "ms-livre1")
public interface Livre1Feign {
        @GetMapping("/livres/{id}")
        Livre1 getLivreById(@PathVariable("id") Long id);

        @GetMapping("/livres")
        List<Livre1> getAllLivres();
}
