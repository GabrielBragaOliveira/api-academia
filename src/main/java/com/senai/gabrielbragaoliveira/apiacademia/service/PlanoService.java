/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.service;

import com.senai.gabrielbragaoliveira.apiacademia.dto.PlanoRequestDTO;
import com.senai.gabrielbragaoliveira.apiacademia.dto.PlanoResponseDTO;
import com.senai.gabrielbragaoliveira.apiacademia.entity.Plano;
import com.senai.gabrielbragaoliveira.apiacademia.exceptions.RecursoNaoEncontradoException;
import com.senai.gabrielbragaoliveira.apiacademia.mapper.PlanoMapper;
import com.senai.gabrielbragaoliveira.apiacademia.repository.PlanoRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Aluno
 */
@Service
public class PlanoService {

    @Autowired
    private PlanoRepository planoRepository;

    @Autowired
    private PlanoMapper planoMapper;

    public List<PlanoResponseDTO> listarTodos() {
        return planoRepository.findAll()
                .stream()
                .map(planoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public PlanoResponseDTO buscarPorId(Long id) {
        Plano plano = planoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Plano não encontrado com ID: " + id));
        return planoMapper.toResponseDTO(plano);
    }

    public PlanoResponseDTO criar(PlanoRequestDTO dto) {
        Plano plano = planoMapper.toEntity(dto);
        plano = planoRepository.save(plano);
        return planoMapper.toResponseDTO(plano);
    }

    public PlanoResponseDTO atualizar(Long id, PlanoRequestDTO dto) {
        Plano existente = planoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Plano não encontrado com ID: " + id));

        existente.setNome(dto.nome());
        existente.setValorMensal(dto.valorMensal());

        Plano atualizado = planoRepository.save(existente);
        return planoMapper.toResponseDTO(atualizado);
    }

    public void deletar(Long id) {
        Plano plano = planoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Plano não encontrado com ID: " + id));

        if (plano.getAlunos() != null && !plano.getAlunos().isEmpty()) {
            throw new IllegalStateException("Não é possível deletar um plano que possui alunos vinculados.");
        }
        planoRepository.deleteById(id);
    }
}
