package com.escola.matricula.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "matriculas")
@Data
public class Matriculas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "aluno_id", nullable = false)
    private Alunos aluno;

    @ManyToOne(optional = false)
    @JoinColumn(name = "disciplina_id", nullable = false)
    private Disciplinas disciplina;

    private LocalDateTime dataMatricula = LocalDateTime.now();

    // ATIVA, TRANCADA ou CANCELADA
    private String status = "ATIVA";
}
