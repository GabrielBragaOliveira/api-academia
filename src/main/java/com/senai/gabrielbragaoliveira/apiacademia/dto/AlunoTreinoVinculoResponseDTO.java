/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.dto;

import java.time.LocalDateTime;

/**
 *
 * @author Aluno
 */
public record AlunoTreinoVinculoResponseDTO(
        Long alunoId,
        String nomeAluno,
        Long treinoId,
        String nomeTreino,
        LocalDateTime dataAssociacao
) {}