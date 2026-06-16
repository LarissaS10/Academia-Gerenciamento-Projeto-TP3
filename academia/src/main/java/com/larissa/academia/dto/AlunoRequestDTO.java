package com.larissa.academia.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
public class AlunoRequestDTO {
    private String nome;
    private String email;
    private LocalDate dataNascimento;
    private Boolean ativo;
    private Long planoId;
}