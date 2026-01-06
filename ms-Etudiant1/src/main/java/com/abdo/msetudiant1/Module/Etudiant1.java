package com.abdo.msetudiant1.Module;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Etudiant1 {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id_etudiant;
    String nom;
    String email;
}
