/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.controller;

import com.senai.gabrielbragaoliveira.apiacademia.dto.AlunoRequestDTO;
import com.senai.gabrielbragaoliveira.apiacademia.dto.AlunoResponseDTO;
import com.senai.gabrielbragaoliveira.apiacademia.service.AlunoService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Aluno
 */
@RestController
@RequestMapping("/api/v1/alunos")
public class AlunoController {

    @Autowired
    private AlunoService alunoService;

    @GetMapping
    public List<AlunoResponseDTO> listarTodos() {
        return alunoService.listarTodos();
    }

    @GetMapping("/{id}")
    public AlunoResponseDTO buscarPorId(@PathVariable Long id) {
        return alunoService.buscarPorId(id);
    }

    @GetMapping("/cpf/{cpf}")
    public AlunoResponseDTO buscarPorCpf(@PathVariable String cpf) {
        return alunoService.buscarPorCpf(cpf);
    }

    @PostMapping("/criar")
    @ResponseStatus(HttpStatus.CREATED)
    public AlunoResponseDTO criar(@Valid @RequestBody AlunoRequestDTO dto) {
        return alunoService.criar(dto);
    }

    @PutMapping("/atualizar/{id}")
    public AlunoResponseDTO atualizar(@PathVariable Long id, @RequestBody AlunoRequestDTO dto) {
        return alunoService.atualizar(id, dto);
    }

    @DeleteMapping("/deletar/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        alunoService.deletar(id);
    }
}
