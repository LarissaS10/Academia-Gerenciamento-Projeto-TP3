package com.larissa.academia.service;

import com.larissa.academia.dto.TreinoRequestDTO;
import com.larissa.academia.model.Instrutor;
import com.larissa.academia.model.Treino;
import com.larissa.academia.repository.InstrutorRepository;
import com.larissa.academia.repository.TreinoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TreinoService {

    private final TreinoRepository treinoRepository;
    private final InstrutorRepository instrutorRepository;

    public TreinoService(TreinoRepository treinoRepository, InstrutorRepository instrutorRepository) {
        this.treinoRepository = treinoRepository;
        this.instrutorRepository = instrutorRepository;
    }

    public Treino cadastrar(TreinoRequestDTO dto) {
        Instrutor instrutor = instrutorRepository.findById(dto.getInstrutorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Instrutor não encontrado!"));

        Treino treino = new Treino();
        treino.setNome(dto.getNome());
        treino.setFocoPrincipal(dto.getFocoPrincipal());
        treino.setInstrutor(instrutor);

        return treinoRepository.save(treino);
    }
}