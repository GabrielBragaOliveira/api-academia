/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.dto;

import com.senai.gabrielbragaoliveira.apiacademia.enums.FormaPagamento;
import com.senai.gabrielbragaoliveira.apiacademia.enums.StatusPagamento;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import java.time.LocalDateTime;

/**
 *
 * @author Aluno
 */
public record PagamentoRequestDTO(
    @PastOrPresent LocalDateTime dataPagamento,
    @NotNull @Positive Double valorPago,
    @NotNull StatusPagamento status,
    @NotNull FormaPagamento formaPagamento,
    @NotNull Long alunoId
) {}