/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.mapper;

import com.senai.gabrielbragaoliveira.apiacademia.dto.TreinoRequestDTO;
import com.senai.gabrielbragaoliveira.apiacademia.dto.TreinoResponseDTO;
import com.senai.gabrielbragaoliveira.apiacademia.entity.Treino;
import org.springframework.stereotype.Component;

/**
 *
 * @author Aluno
 */
@Component
public class TreinoMapper {

    public Treino toEntity(TreinoRequestDTO dto) {
        if (dto == null) return null;

        Treino treino = new Treino();
        treino.setNome(dto.nome());
        treino.setDescricao(dto.descricao());
        treino.setNivel(dto.nivel());
        return treino;
    }

    public TreinoResponseDTO toResponseDTO(Treino treino) {
        if (treino == null) return null;

        return new TreinoResponseDTO(
            treino.getId(),
            treino.getNome(),
            treino.getDescricao(),
            treino.getNivel()
        );
    }
}