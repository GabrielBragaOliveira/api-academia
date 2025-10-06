/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.service;

import com.senai.gabrielbragaoliveira.apiacademia.dto.PagamentoRequestDTO;
import com.senai.gabrielbragaoliveira.apiacademia.dto.PagamentoResponseDTO;
import com.senai.gabrielbragaoliveira.apiacademia.entity.Aluno;
import com.senai.gabrielbragaoliveira.apiacademia.entity.Pagamento;
import com.senai.gabrielbragaoliveira.apiacademia.exceptions.RecursoNaoEncontradoException;
import com.senai.gabrielbragaoliveira.apiacademia.mapper.PagamentoMapper;
import com.senai.gabrielbragaoliveira.apiacademia.repository.AlunoRepository;
import com.senai.gabrielbragaoliveira.apiacademia.repository.PagamentoRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Aluno
 */
@Service
public class PagamentoService {

    @Autowired
    private PagamentoRepository pagamentoRepository;
    
    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private PagamentoMapper pagamentoMapper;

    public List<PagamentoResponseDTO> listarTodos() {
        return pagamentoRepository.findAll()
                .stream()
                .map(pagamentoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public PagamentoResponseDTO buscarPorId(Long id) {
        Pagamento pagamento = pagamentoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pagamento não encontrado com ID: " + id));
        return pagamentoMapper.toResponseDTO(pagamento);
    }

    public PagamentoResponseDTO criar(PagamentoRequestDTO dto) {
        Pagamento pagamento = pagamentoMapper.toEntity(dto);
        if (pagamento.getDataPagamento() == null) {
            pagamento.setDataPagamento(LocalDateTime.now());
        }
        pagamento = pagamentoRepository.save(pagamento);
        return pagamentoMapper.toResponseDTO(pagamento);
    }

    public PagamentoResponseDTO atualizar(Long id, PagamentoRequestDTO dto) {
        Pagamento existente = pagamentoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pagamento não encontrado com ID: " + id));

        existente.setDataPagamento(dto.dataPagamento());
        existente.setValorPago(dto.valorPago());
        existente.setStatus(dto.status());
        existente.setFormaPagamento(dto.formaPagamento());

        if (dto.alunoId() != null) {
            Aluno aluno = alunoRepository.findById(dto.alunoId())
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado com ID: " + dto.alunoId()));
            existente.setAluno(aluno);
        }

        Pagamento atualizado = pagamentoRepository.save(existente);
        return pagamentoMapper.toResponseDTO(atualizado);
    }

    public void deletar(Long id) {
        if (!pagamentoRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Pagamento não encontrado com ID: " + id);
        }
        pagamentoRepository.deleteById(id);
    }
}
