package com.larissa.academia.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AvaliacaoFisicaRequestDTO {
    private Long alunoId;
    private Double peso;
    private Double altura;
    private Double percentualGordura;
    private String anotacoesMedicas;
}