package com.escola.matricula.controller;

import com.escola.matricula.model.Disciplinas;
import com.escola.matricula.repository.DisciplinaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/disciplinas")
@CrossOrigin(origins = "*")
public class DisciplinaController {

    @Autowired
    private DisciplinaRepository disciplinaRepository;

    @GetMapping
    public List<Disciplinas> listar() {
        return disciplinaRepository.findAll();
    }

    @PostMapping
    public Disciplinas salvar(@RequestBody Disciplinas disciplina) {
        return disciplinaRepository.save(disciplina);
    }
    
}
