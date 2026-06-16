package com.larissa.academia.config;

import com.larissa.academia.model.Aluno;
import com.larissa.academia.model.AlunoTreino;
import com.larissa.academia.model.AvaliacaoFisica;
import com.larissa.academia.model.Instrutor;
import com.larissa.academia.model.Plano;
import com.larissa.academia.model.Treino;
import com.larissa.academia.repository.AlunoRepository;
import com.larissa.academia.repository.AlunoTreinoRepository;
import com.larissa.academia.repository.AvaliacaoFisicaRepository;
import com.larissa.academia.repository.InstrutorRepository;
import com.larissa.academia.repository.PlanoRepository;
import com.larissa.academia.repository.TreinoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {

    private final PlanoRepository planoRepository;
    private final InstrutorRepository instrutorRepository;
    private final AlunoRepository alunoRepository;
    private final TreinoRepository treinoRepository;
    private final AlunoTreinoRepository  alunoTreinoRepository;
    private final AvaliacaoFisicaRepository avaliacaoFisicaRepository;

    public DataLoader(PlanoRepository planoRepository,
                      InstrutorRepository instrutorRepository,
                      AlunoRepository alunoRepository,
                      TreinoRepository treinoRepository,
                      AlunoTreinoRepository alunoTreinoRepository,
                      AvaliacaoFisicaRepository avaliacaoFisicaRepository) {
        this.planoRepository = planoRepository;
        this.instrutorRepository = instrutorRepository;
        this.alunoRepository = alunoRepository;
        this.treinoRepository = treinoRepository;
        this.alunoTreinoRepository = alunoTreinoRepository;
        this.avaliacaoFisicaRepository = avaliacaoFisicaRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        Plano basico = new Plano();
        basico.setNome("Básico");
        basico.setValor(new BigDecimal("99.90"));
        planoRepository.save(basico);

        Plano premium = new Plano();
        premium.setNome("Premium");
        premium.setValor(new BigDecimal("199.90"));
        planoRepository.save(premium);

        Instrutor instrutor1 = new Instrutor();
        instrutor1.setNome("Larissa Souza");
        instrutor1.setCref("123456-G/RS");
        instrutorRepository.save(instrutor1);

        Instrutor instrutor2 = new Instrutor();
        instrutor2.setNome("Elias Flach");
        instrutor2.setCref("654321-G/RS");
        instrutorRepository.save(instrutor2);

        Aluno aluno1 = new Aluno();
        aluno1.setNome("Mellany Souza Flach");
        aluno1.setEmail("mellany@email.com");
        aluno1.setDataNascimento(LocalDate.of(2000, 5, 15));
        aluno1.setAtivo(true);
        aluno1.setPlano(basico);
        alunoRepository.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Apolo Souza Flach");
        aluno2.setEmail("apolo@email.com");
        aluno2.setDataNascimento(LocalDate.of(1998, 3, 22));
        aluno2.setAtivo(true);
        aluno2.setPlano(premium);
        alunoRepository.save(aluno2);

        Aluno aluno3 = new Aluno();
        aluno3.setNome("Perola Souza Flach");
        aluno3.setEmail("perola@email.com");
        aluno3.setDataNascimento(LocalDate.of(1998, 3, 22));
        aluno3.setAtivo(true);
        aluno3.setPlano(premium);
        alunoRepository.save(aluno3);

        Treino treino1 = new Treino();
        treino1.setNome("Treino A");
        treino1.setFocoPrincipal("Hipertrofia");
        treino1.setInstrutor(instrutor1);
        treinoRepository.save(treino1);

        Treino treino2 = new Treino();
        treino2.setNome("Treino B");
        treino2.setFocoPrincipal("Resistência");
        treino2.setInstrutor(instrutor2);
        treinoRepository.save(treino2);

        Treino treino3 = new Treino();
        treino3.setNome("Treino C");
        treino3.setFocoPrincipal("Flexibilidade");
        treino3.setInstrutor(instrutor1);
        treinoRepository.save(treino3);

        for (int i = 0; i < 5; i++) {
            AlunoTreino at = new AlunoTreino();
            at.setAluno(aluno1);
            at.setTreino(i % 2 == 0 ? treino1 : treino2);
            at.setDataInicio(LocalDate.now());
            at.setConcluido(true);
            alunoTreinoRepository.save(at);
        }

        for (int i = 0; i < 3; i++) {
            AlunoTreino at = new AlunoTreino();
            at.setAluno(aluno2);
            at.setTreino(i % 2 == 0 ? treino2 : treino3);
            at.setDataInicio(LocalDate.now());
            at.setConcluido(true);
            alunoTreinoRepository.save(at);
        }

        for (int i = 0; i < 2; i++) {
            AlunoTreino at = new AlunoTreino();
            at.setAluno(aluno3);
            at.setTreino(treino3);
            at.setDataInicio(LocalDate.now());
            at.setConcluido(true);
            alunoTreinoRepository.save(at);
        }

        AvaliacaoFisica avaliacao1 = new AvaliacaoFisica();
        avaliacao1.setAlunoId(1L);
        avaliacao1.setPeso(70.5);
        avaliacao1.setAltura(1.68);
        avaliacao1.setPercentualGordura(18.5);
        avaliacao1.setAnotacoesMedicas("Aluna com boa disposição, sem restrições médicas.");
        avaliacaoFisicaRepository.save(avaliacao1);
    }
}