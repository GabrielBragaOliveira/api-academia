/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.dto;

import com.senai.gabrielbragaoliveira.apiacademia.enums.NivelTreino;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 *
 * @author Aluno
 */
public record TreinoRequestDTO(
    @NotBlank String nome,
    @NotBlank String descricao,
    @NotNull NivelTreino nivel
) {}