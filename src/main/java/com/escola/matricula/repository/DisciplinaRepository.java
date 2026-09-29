package com.escola.matricula.repository;

import com.escola.matricula.model.Disciplinas;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DisciplinaRepository extends JpaRepository<Disciplinas, Long> {
}