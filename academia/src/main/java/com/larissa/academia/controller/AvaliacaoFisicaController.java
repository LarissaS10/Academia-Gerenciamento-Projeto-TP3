package com.larissa.academia.controller;

import com.larissa.academia.dto.AvaliacaoFisicaRequestDTO;
import com.larissa.academia.model.AvaliacaoFisica;
import com.larissa.academia.service.AvaliacaoFisicaService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/avaliacoes")
public class AvaliacaoFisicaController {

    private final AvaliacaoFisicaService avaliacaoFisicaService;

    public AvaliacaoFisicaController(AvaliacaoFisicaService avaliacaoFisicaService) {
        this.avaliacaoFisicaService = avaliacaoFisicaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AvaliacaoFisica cadastrar(@RequestBody AvaliacaoFisicaRequestDTO dto) {
        return avaliacaoFisicaService.cadastrar(dto);
    }

    @GetMapping("/aluno/{alunoId}")
    public List<AvaliacaoFisica> listarPorAluno(@PathVariable Long alunoId) {
        return avaliacaoFisicaService.listarPorAluno(alunoId);
    }
}