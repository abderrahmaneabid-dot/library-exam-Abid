package com.abdo.msemprunte1.Module;

import com.abdo.msemprunte1.Entities.Etudiant1;
import com.abdo.msemprunte1.Entities.Livre1;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Emprunt1 {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id_emprunt1;
    private Long id_etudiant1;
    private Long id_livre1;
    private LocalDate dateEmprunt1;
    private  LocalDate dateRetour1;

    @Transient
    private Etudiant1 etudiant1;
    @Transient
    private Livre1 livre1;


}
