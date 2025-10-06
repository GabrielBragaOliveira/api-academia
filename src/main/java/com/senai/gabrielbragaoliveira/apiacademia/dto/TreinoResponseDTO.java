/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.dto;

import com.senai.gabrielbragaoliveira.apiacademia.enums.NivelTreino;


/**
 *
 * @author Aluno
 */
public record TreinoResponseDTO(
    Long id,
    String nome,
    String descricao,
    NivelTreino nivel
) {}
