/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import java.time.LocalDate;
import org.hibernate.validator.constraints.br.CPF;

/**
 *
 * @author Aluno
 */
public record AlunoRequestDTO(
    @NotBlank String nome,
    @NotBlank @CPF String cpf, 
    @NotNull @Past LocalDate dataNascimento,
    boolean ativo,
    @NotNull Long planoId
) {}