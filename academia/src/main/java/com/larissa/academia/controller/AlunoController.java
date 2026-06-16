package com.larissa.academia.controller;

import com.larissa.academia.dto.AlunoRequestDTO;
import com.larissa.academia.model.Aluno;
import com.larissa.academia.service.AlunoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Aluno cadastrar(@RequestBody AlunoRequestDTO dto) {
        return alunoService.cadastrar(dto);
    }

    @GetMapping("/ativos")
    public List<Aluno> listarAtivos() {
        return alunoService.listarAtivos();
    }
}