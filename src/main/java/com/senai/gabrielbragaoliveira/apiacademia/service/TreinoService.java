/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.service;

import com.senai.gabrielbragaoliveira.apiacademia.dto.TreinoRequestDTO;
import com.senai.gabrielbragaoliveira.apiacademia.dto.TreinoResponseDTO;
import com.senai.gabrielbragaoliveira.apiacademia.entity.Treino;
import com.senai.gabrielbragaoliveira.apiacademia.exceptions.RecursoNaoEncontradoException;
import com.senai.gabrielbragaoliveira.apiacademia.mapper.TreinoMapper;
import com.senai.gabrielbragaoliveira.apiacademia.repository.TreinoRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Aluno
 */
@Service
public class TreinoService {

    @Autowired
    private TreinoRepository treinoRepository;

    @Autowired
    private TreinoMapper treinoMapper;

    public List<TreinoResponseDTO> listarTodos() {
        return treinoRepository.findAll()
                .stream()
                .map(treinoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public TreinoResponseDTO buscarPorId(Long id) {
        Treino treino = treinoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Treino não encontrado com ID: " + id));
        return treinoMapper.toResponseDTO(treino);
    }

    public TreinoResponseDTO criar(TreinoRequestDTO dto) {
        Treino treino = treinoMapper.toEntity(dto);
        treino = treinoRepository.save(treino);
        return treinoMapper.toResponseDTO(treino);
    }

    public TreinoResponseDTO atualizar(Long id, TreinoRequestDTO dto) {
        Treino existente = treinoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Treino não encontrado com ID: " + id));

        existente.setNome(dto.nome());
        existente.setDescricao(dto.descricao());
        existente.setNivel(dto.nivel());

        Treino atualizado = treinoRepository.save(existente);
        return treinoMapper.toResponseDTO(atualizado);
    }

    @Transactional
    public void deletar(Long id) {
        Treino treino = treinoRepository.findByIdComVinculos(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Treino não encontrado com ID: " + id));

        if (treino.getVinculos() != null && !treino.getVinculos().isEmpty()) {
            throw new IllegalStateException("Não é possível deletar um treino com alunos vinculados.");
        }

        treinoRepository.delete(treino);
    }
}
