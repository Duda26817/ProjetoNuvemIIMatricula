package com.escola.matricula.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "disciplinas")
@Data
public class Disciplinas {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String responsavel;
}