/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.dto;

import java.time.LocalDate;

/**
 *
 * @author Aluno
 */
public record AlunoResponseDTO(
        Long id,
        String nome,
        String cpf,
        LocalDate dataNascimento,
        boolean ativo,
        Long planoId,
        String nomePlano
) {}
