package com.larissa.academia.controller;

import com.larissa.academia.dto.RankingAlunoDTO;
import com.larissa.academia.service.RankingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ranking")
public class RankingController {

    private final RankingService rankingService;

    public RankingController(RankingService rankingService) {
        this.rankingService = rankingService;
    }

    @GetMapping
    public List<RankingAlunoDTO> getRanking() {
        return rankingService.getRanking();
    }
}