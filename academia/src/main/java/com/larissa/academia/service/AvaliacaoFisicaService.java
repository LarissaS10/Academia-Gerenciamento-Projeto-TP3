package com.larissa.academia.service;

import com.larissa.academia.dto.AvaliacaoFisicaRequestDTO;
import com.larissa.academia.model.AvaliacaoFisica;
import com.larissa.academia.repository.AvaliacaoFisicaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AvaliacaoFisicaService {

    private final AvaliacaoFisicaRepository avaliacaoFisicaRepository;

    public AvaliacaoFisicaService(AvaliacaoFisicaRepository avaliacaoFisicaRepository) {
        this.avaliacaoFisicaRepository = avaliacaoFisicaRepository;
    }

    public AvaliacaoFisica cadastrar(AvaliacaoFisicaRequestDTO dto) {
        AvaliacaoFisica avaliacao = new AvaliacaoFisica();
        avaliacao.setAlunoId(dto.getAlunoId());
        avaliacao.setPeso(dto.getPeso());
        avaliacao.setAltura(dto.getAltura());
        avaliacao.setPercentualGordura(dto.getPercentualGordura());
        avaliacao.setAnotacoesMedicas(dto.getAnotacoesMedicas());
        return avaliacaoFisicaRepository.save(avaliacao);
    }

    public List<AvaliacaoFisica> listarPorAluno(Long alunoId) {
        return avaliacaoFisicaRepository.findByAlunoId(alunoId);
    }
}