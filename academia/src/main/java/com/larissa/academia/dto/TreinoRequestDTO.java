package com.larissa.academia.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TreinoRequestDTO {
    private String nome;
    private String focoPrincipal;
    private Long instrutorId;
}