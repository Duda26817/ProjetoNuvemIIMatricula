package com.escola.matricula.controller;

import com.escola.matricula.model.Alunos;
import com.escola.matricula.model.Disciplinas;
import com.escola.matricula.model.Matriculas;
import com.escola.matricula.repository.AlunoRepository;
import com.escola.matricula.repository.DisciplinaRepository;
import com.escola.matricula.repository.MatriculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Endpoint central do Sistema de Gestão de Matrículas: liga um aluno a uma
 * disciplina. É aqui que a regra de negócio "matricular" e "cancelar
 * matrícula" realmente acontece, em vez de apenas marcar um campo de texto
 * no cadastro do aluno.
 */
@RestController
@RequestMapping("/matriculas")
@CrossOrigin(origins = "*")
public class MatriculaController {

    @Autowired
    private MatriculaRepository matriculaRepository;

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private DisciplinaRepository disciplinaRepository;

    @GetMapping
    public List<Matriculas> listar() {
        return matriculaRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> matricular(@RequestBody Map<String, Long> payload) {
        Long alunoId = payload.get("alunoId");
        Long disciplinaId = payload.get("disciplinaId");

        Alunos aluno = alunoRepository.findById(alunoId)
                .orElse(null);
        Disciplinas disciplina = disciplinaRepository.findById(disciplinaId)
                .orElse(null);

        if (aluno == null || disciplina == null) {
            return ResponseEntity.badRequest().body("Aluno ou disciplina não encontrados");
        }

        Matriculas matricula = new Matriculas();
        matricula.setAluno(aluno);
        matricula.setDisciplina(disciplina);
        matricula.setStatus("ATIVA");

        return ResponseEntity.ok(matriculaRepository.save(matricula));
    }

    @PutMapping("/{id}/cancelar")
    public ResponseEntity<?> cancelar(@PathVariable Long id) {
        return matriculaRepository.findById(id).map(m -> {
            m.setStatus("CANCELADA");
            return ResponseEntity.ok(matriculaRepository.save(m));
        }).orElse(ResponseEntity.notFound().build());
    }
}
