package com.escola.matricula.controller;

import com.escola.matricula.model.Alunos;
import com.escola.matricula.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
@CrossOrigin(origins = "*")
public class AlunoController {

    @Autowired
    private AlunoRepository alunoRepository;

    @GetMapping
    public List<Alunos> listar() {
        return alunoRepository.findAll();
    }

    @PostMapping
    public Alunos salvar(@RequestBody Alunos aluno) {
        return alunoRepository.save(aluno);
    }

}