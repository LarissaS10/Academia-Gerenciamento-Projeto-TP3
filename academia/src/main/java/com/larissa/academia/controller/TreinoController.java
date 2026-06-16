package com.larissa.academia.controller;

import com.larissa.academia.dto.TreinoRequestDTO;
import com.larissa.academia.model.Treino;
import com.larissa.academia.service.TreinoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/treinos")
public class TreinoController {

    private final TreinoService treinoService;

    public TreinoController(TreinoService treinoService) {
        this.treinoService = treinoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Treino cadastrar(@RequestBody TreinoRequestDTO dto) {
        return treinoService.cadastrar(dto);
    }
}