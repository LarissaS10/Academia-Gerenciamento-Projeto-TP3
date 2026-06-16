package com.larissa.academia.repository;

import com.larissa.academia.dto.RankingAlunoDTO;
import com.larissa.academia.model.AlunoTreino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AlunoTreinoRepository extends JpaRepository<AlunoTreino, Long> {

    @Query("SELECT new com.larissa.academia.dto.RankingAlunoDTO(a.nome, COUNT(at)) " +
            "FROM AlunoTreino at " +
            "JOIN at.aluno a " +
            "WHERE at.concluido = true " +
            "GROUP BY a.nome " +
            "ORDER BY COUNT(at) DESC")
    List<RankingAlunoDTO> rankingAlunos();
}