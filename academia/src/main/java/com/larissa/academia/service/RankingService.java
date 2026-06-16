package com.larissa.academia.service;

import com.larissa.academia.dto.RankingAlunoDTO;
import com.larissa.academia.repository.AlunoTreinoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RankingService {

    private final AlunoTreinoRepository alunoTreinoRepository;

    public RankingService(AlunoTreinoRepository alunoTreinoRepository) {
        this.alunoTreinoRepository = alunoTreinoRepository;
    }

    public List<RankingAlunoDTO> getRanking() {
        return alunoTreinoRepository.rankingAlunos();
    }
}