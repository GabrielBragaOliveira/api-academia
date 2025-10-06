/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.mapper;

import com.senai.gabrielbragaoliveira.apiacademia.dto.PlanoRequestDTO;
import com.senai.gabrielbragaoliveira.apiacademia.dto.PlanoResponseDTO;
import com.senai.gabrielbragaoliveira.apiacademia.entity.Plano;
import org.springframework.stereotype.Component;

/**
 *
 * @author Aluno
 */
@Component
public class PlanoMapper {

    public Plano toEntity(PlanoRequestDTO dto) {
        if (dto == null) return null;

        Plano plano = new Plano();
        plano.setNome(dto.nome());
        plano.setValorMensal(dto.valorMensal());
        return plano;
    }

    public PlanoResponseDTO toResponseDTO(Plano plano) {
        if (plano == null) return null;

        return new PlanoResponseDTO(
            plano.getId(),
            plano.getNome(),
            plano.getValorMensal()
        );
    }
}