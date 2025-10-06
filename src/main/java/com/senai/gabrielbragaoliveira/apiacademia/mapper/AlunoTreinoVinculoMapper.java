/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.mapper;

import com.senai.gabrielbragaoliveira.apiacademia.dto.AlunoTreinoVinculoRequestDTO;
import com.senai.gabrielbragaoliveira.apiacademia.dto.AlunoTreinoVinculoResponseDTO;
import com.senai.gabrielbragaoliveira.apiacademia.entity.AlunoTreinoVinculo;
import com.senai.gabrielbragaoliveira.apiacademia.repository.AlunoRepository;
import com.senai.gabrielbragaoliveira.apiacademia.repository.TreinoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 *
 * @author Aluno
 */
@Component
public class AlunoTreinoVinculoMapper {

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private TreinoRepository treinoRepository;

    public AlunoTreinoVinculo toEntity(AlunoTreinoVinculoRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        AlunoTreinoVinculo vinculo = new AlunoTreinoVinculo();
        vinculo.setDataAssociacao(dto.dataAssociacao());

        if (dto.alunoId() != null) {
            vinculo.setAluno(
                    alunoRepository.findById(dto.alunoId())
                            .orElseThrow(() -> new RuntimeException("Aluno não encontrado com ID: " + dto.alunoId()))
            );
        }
        if (dto.treinoId() != null) {
            vinculo.setTreino(
                    treinoRepository.findById(dto.treinoId())
                            .orElseThrow(() -> new RuntimeException("Treino não encontrado com ID: " + dto.treinoId()))
            );
        }

        return vinculo;
    }

    public AlunoTreinoVinculoResponseDTO toResponseDTO(AlunoTreinoVinculo vinculo) {
        if (vinculo == null) {
            return null;
        }

        return new AlunoTreinoVinculoResponseDTO(
                vinculo.getAluno() != null ? vinculo.getAluno().getId() : null,
                vinculo.getAluno() != null ? vinculo.getAluno().getNome() : null,
                vinculo.getTreino() != null ? vinculo.getTreino().getId() : null,
                vinculo.getTreino() != null ? vinculo.getTreino().getNome() : null,
                vinculo.getDataAssociacao()
        );
    }
}
