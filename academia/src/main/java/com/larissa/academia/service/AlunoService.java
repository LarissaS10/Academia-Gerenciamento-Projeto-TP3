package com.larissa.academia.service;

import com.larissa.academia.dto.AlunoRequestDTO;
import com.larissa.academia.model.Aluno;
import com.larissa.academia.model.Plano;
import com.larissa.academia.repository.AlunoRepository;
import com.larissa.academia.repository.PlanoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final PlanoRepository planoRepository;

    public AlunoService(AlunoRepository alunoRepository, PlanoRepository planoRepository) {
        this.alunoRepository = alunoRepository;
        this.planoRepository = planoRepository;
    }

    public Aluno cadastrar(AlunoRequestDTO dto) {
        Plano plano = planoRepository.findById(dto.getPlanoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Plano não encontrado!"));

        Aluno aluno = new Aluno();
        aluno.setNome(dto.getNome());
        aluno.setEmail(dto.getEmail());
        aluno.setDataNascimento(dto.getDataNascimento());
        aluno.setAtivo(dto.getAtivo());
        aluno.setPlano(plano);

        return alunoRepository.save(aluno);
    }

    public List<Aluno> listarAtivos() {
        return alunoRepository.findAll()
                .stream()
                .filter(a -> Boolean.TRUE.equals(a.getAtivo()))
                .toList();
    }
}