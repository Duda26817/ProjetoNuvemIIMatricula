package com.escola.matricula.repository;

import com.escola.matricula.model.Matriculas;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatriculaRepository extends JpaRepository<Matriculas, Long> {
}
