/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.mapper;

import com.senai.gabrielbragaoliveira.apiacademia.dto.AlunoRequestDTO;
import com.senai.gabrielbragaoliveira.apiacademia.dto.AlunoResponseDTO;
import com.senai.gabrielbragaoliveira.apiacademia.entity.Aluno;
import com.senai.gabrielbragaoliveira.apiacademia.repository.PlanoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 *
 * @author Aluno
 */
@Component
public class AlunoMapper {

    @Autowired
    private PlanoRepository planoRepository;

    public Aluno toEntity(AlunoRequestDTO dto) {
        if (dto == null) return null;

        Aluno aluno = new Aluno();
        aluno.setNome(dto.nome());
        aluno.setCpf(dto.cpf());
        aluno.setDataNascimento(dto.dataNascimento());
        aluno.setAtivo(dto.ativo());

        if (dto.planoId() != null) {
            aluno.setPlano(planoRepository.findById(dto.planoId()).orElse(null));
        }

        return aluno;
    }

    public AlunoResponseDTO toResponseDTO(Aluno aluno) {
        if (aluno == null) return null;

        return new AlunoResponseDTO(
                aluno.getId(),
                aluno.getNome(),
                aluno.getCpf(),
                aluno.getDataNascimento(),
                aluno.isAtivo(),
                aluno.getPlano() != null ? aluno.getPlano().getId() : null,
                aluno.getPlano() != null ? aluno.getPlano().getNome() : null
        );
    }
}