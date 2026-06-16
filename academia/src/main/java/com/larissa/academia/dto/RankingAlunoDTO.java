package com.larissa.academia.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RankingAlunoDTO {
    private String nomeAluno;
    private Long totalConcluidos;
}