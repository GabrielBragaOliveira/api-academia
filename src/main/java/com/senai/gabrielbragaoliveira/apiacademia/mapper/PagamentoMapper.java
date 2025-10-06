/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.mapper;

import com.senai.gabrielbragaoliveira.apiacademia.dto.PagamentoRequestDTO;
import com.senai.gabrielbragaoliveira.apiacademia.dto.PagamentoResponseDTO;
import com.senai.gabrielbragaoliveira.apiacademia.entity.Aluno;
import com.senai.gabrielbragaoliveira.apiacademia.entity.Pagamento;
import com.senai.gabrielbragaoliveira.apiacademia.exceptions.RecursoNaoEncontradoException;
import com.senai.gabrielbragaoliveira.apiacademia.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 *
 * @author Aluno
 */
@Component
public class PagamentoMapper {

    @Autowired
    private AlunoRepository alunoRepository;

    public Pagamento toEntity(PagamentoRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        Pagamento pagamento = new Pagamento();
        pagamento.setDataPagamento(dto.dataPagamento());
        pagamento.setValorPago(dto.valorPago());
        pagamento.setStatus(dto.status());
        pagamento.setFormaPagamento(dto.formaPagamento());

        if (dto.alunoId() != null) {
            Aluno aluno = alunoRepository.findById(dto.alunoId())
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado com ID: " + dto.alunoId()));

            pagamento.setAluno(aluno);
        }

        return pagamento;
    }

    public PagamentoResponseDTO toResponseDTO(Pagamento pagamento) {
        if (pagamento == null) {
            return null;
        }

        return new PagamentoResponseDTO(
                pagamento.getId(),
                pagamento.getDataPagamento(),
                pagamento.getValorPago(),
                pagamento.getStatus(),
                pagamento.getFormaPagamento(),
                pagamento.getAluno() != null ? pagamento.getAluno().getId() : null,
                pagamento.getAluno() != null ? pagamento.getAluno().getNome() : null
        );
    }
}
