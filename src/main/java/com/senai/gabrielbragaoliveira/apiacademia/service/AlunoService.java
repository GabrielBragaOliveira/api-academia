/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.service;

import com.senai.gabrielbragaoliveira.apiacademia.dto.AlunoRequestDTO;
import com.senai.gabrielbragaoliveira.apiacademia.dto.AlunoResponseDTO;
import com.senai.gabrielbragaoliveira.apiacademia.entity.Aluno;
import com.senai.gabrielbragaoliveira.apiacademia.entity.Plano;
import com.senai.gabrielbragaoliveira.apiacademia.mapper.AlunoMapper;
import com.senai.gabrielbragaoliveira.apiacademia.repository.AlunoRepository;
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
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private PlanoRepository planoRepository;

    @Autowired
    private AlunoMapper alunoMapper;

    public List<AlunoResponseDTO> listarTodos() {
        return alunoRepository.findAll()
                .stream()
                .map(alunoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public AlunoResponseDTO buscarPorId(Long id) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com ID: " + id));
        return alunoMapper.toResponseDTO(aluno);
    }

    public AlunoResponseDTO buscarPorCpf(String cpf) {
        Aluno aluno = alunoRepository.findByCpf(cpf)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com CPF: " + cpf));
        return alunoMapper.toResponseDTO(aluno);
    }

    public AlunoResponseDTO criar(AlunoRequestDTO dto) {
        Aluno aluno = alunoMapper.toEntity(dto);
        aluno = alunoRepository.save(aluno);
        return alunoMapper.toResponseDTO(aluno);
    }

    public AlunoResponseDTO atualizar(Long id, AlunoRequestDTO dto) {
        Aluno existente = alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com ID: " + id));

        existente.setNome(dto.nome());
        existente.setCpf(dto.cpf());
        existente.setDataNascimento(dto.dataNascimento());
        existente.setAtivo(dto.ativo());

        if (dto.planoId() != null) {
            Plano plano = planoRepository.findById(dto.planoId())
                    .orElseThrow(() -> new RuntimeException("Plano não encontrado com ID: " + dto.planoId()));
            existente.setPlano(plano);
        }

        Aluno atualizado = alunoRepository.save(existente);
        return alunoMapper.toResponseDTO(atualizado);
    }

    public void deletar(Long id) {
        if (!alunoRepository.existsById(id)) {
            throw new RuntimeException("Aluno não encontrado com ID: " + id);
        }
        alunoRepository.deleteById(id);
    }
}
