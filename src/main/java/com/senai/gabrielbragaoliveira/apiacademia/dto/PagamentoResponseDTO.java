/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.dto;

import com.senai.gabrielbragaoliveira.apiacademia.enums.FormaPagamento;
import com.senai.gabrielbragaoliveira.apiacademia.enums.StatusPagamento;
import java.time.LocalDateTime;

/**
 *
 * @author Aluno
 */
public record PagamentoResponseDTO(
    Long id,
    LocalDateTime dataPagamento,
    Double valorPago,
    StatusPagamento status,
    FormaPagamento formaPagamento,
    Long alunoId,
    String nomeAluno
) {}
