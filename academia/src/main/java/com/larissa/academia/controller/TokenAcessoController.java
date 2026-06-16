package com.larissa.academia.controller;

import com.larissa.academia.service.TokenAcessoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/catraca")
public class TokenAcessoController {

    private final TokenAcessoService tokenAcessoService;

    public TokenAcessoController(TokenAcessoService tokenAcessoService) {
        this.tokenAcessoService = tokenAcessoService;
    }

    @PostMapping("/token/{alunoId}")
    public String gerarToken(@PathVariable Long alunoId) {
        return tokenAcessoService.gerarToken(alunoId);
    }

    @GetMapping("/validar/{alunoId}")
    public String validarToken(@PathVariable Long alunoId, @RequestParam String token) {
        boolean valido = tokenAcessoService.validarToken(alunoId, token);
        return valido ? "Acesso liberado!" : "Token inválido ou expirado!";
    }
}