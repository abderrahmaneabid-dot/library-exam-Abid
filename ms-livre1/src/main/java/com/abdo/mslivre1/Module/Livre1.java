package com.abdo.mslivre1.Module;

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
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class Livre1 {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_livre;
    private String title;
    private String author;
}
