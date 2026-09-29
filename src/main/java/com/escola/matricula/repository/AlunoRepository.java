package com.escola.matricula.repository;

import com.escola.matricula.model.Alunos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Alunos, Long> {
}