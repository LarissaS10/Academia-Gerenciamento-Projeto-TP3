package com.larissa.academia.repository;

import com.larissa.academia.model.AvaliacaoFisica;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface AvaliacaoFisicaRepository extends MongoRepository<AvaliacaoFisica, String> {
    List<AvaliacaoFisica> findByAlunoId(Long alunoId);
}