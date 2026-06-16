package com.larissa.academia.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class TokenAcessoService {

    private final RedisTemplate<String, String> redisTemplate;

    public TokenAcessoService(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public String gerarToken(Long alunoId) {
        String token = UUID.randomUUID().toString();
        String chave = "token:aluno:" + alunoId;
        redisTemplate.opsForValue().set(chave, token, 5, TimeUnit.MINUTES);
        return token;
    }

    public boolean validarToken(Long alunoId, String token) {
        String chave = "token:aluno:" + alunoId;
        String tokenArmazenado = redisTemplate.opsForValue().get(chave);
        return token.equals(tokenArmazenado);
    }
}