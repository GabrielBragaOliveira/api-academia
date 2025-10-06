/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.service;

import com.senai.gabrielbragaoliveira.apiacademia.entity.AlunoTreinoVinculo;
import com.senai.gabrielbragaoliveira.apiacademia.entity.AlunoTreinoVinculoId;
import com.senai.gabrielbragaoliveira.apiacademia.repository.AlunoRepository;
import com.senai.gabrielbragaoliveira.apiacademia.repository.AlunoTreinoVinculoRepository;
import com.senai.gabrielbragaoliveira.apiacademia.repository.TreinoRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 *
 * @author Aluno
 */
@Service
public class AlunoTreinoVinculoService {

    private final AlunoTreinoVinculoRepository vinculoRepository;
    private final AlunoRepository alunoRepository;
    private final TreinoRepository treinoRepository;

    public AlunoTreinoVinculoService(
            AlunoTreinoVinculoRepository vinculoRepository,
            AlunoRepository alunoRepository,
            TreinoRepository treinoRepository) {
        this.vinculoRepository = vinculoRepository;
        this.alunoRepository = alunoRepository;
        this.treinoRepository = treinoRepository;
    }

    public List<AlunoTreinoVinculo> listarTodos() {
        return vinculoRepository.findAll();
    }

    public Optional<AlunoTreinoVinculo> buscarPorId(Long alunoId, Long treinoId) {
        AlunoTreinoVinculoId id = new AlunoTreinoVinculoId();
        id.setAlunoId(alunoId);
        id.setTreinoId(treinoId);
        return vinculoRepository.findById(id);
    }

    public AlunoTreinoVinculo salvar(AlunoTreinoVinculo vinculo) {
        if (vinculo.getAluno() == null || vinculo.getTreino() == null) {
            throw new IllegalArgumentException("Aluno e Treino não podem ser nulos.");
        }

        AlunoTreinoVinculoId id = new AlunoTreinoVinculoId();
        id.setAlunoId(vinculo.getAluno().getId());
        id.setTreinoId(vinculo.getTreino().getId());

        vinculo.setId(id);

        if (vinculo.getDataAssociacao() == null) {
            vinculo.setDataAssociacao(LocalDateTime.now());
        }

        return vinculoRepository.save(vinculo);
    }

    public void removerVinculo(Long alunoId, Long treinoId) {
        AlunoTreinoVinculoId id = new AlunoTreinoVinculoId();
        id.setAlunoId(alunoId);
        id.setTreinoId(treinoId);
        if (!vinculoRepository.existsById(id)) {
            throw new RuntimeException("Vínculo Aluno/Treino não encontrado");
        }
        vinculoRepository.deleteById(id);
    }
}
