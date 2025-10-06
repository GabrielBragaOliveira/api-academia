/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import java.time.LocalDateTime;

/**
 *
 * @author Aluno
 */
public record AlunoTreinoVinculoRequestDTO(
    @NotNull Long alunoId,
    @NotNull Long treinoId,
    @PastOrPresent LocalDateTime dataAssociacao
) {}