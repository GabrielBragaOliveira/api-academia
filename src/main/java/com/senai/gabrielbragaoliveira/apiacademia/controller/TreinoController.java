/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.controller;

import com.senai.gabrielbragaoliveira.apiacademia.dto.TreinoRequestDTO;
import com.senai.gabrielbragaoliveira.apiacademia.dto.TreinoResponseDTO;
import com.senai.gabrielbragaoliveira.apiacademia.service.TreinoService;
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
@RequestMapping("/api/v1/treinos")
public class TreinoController {

    @Autowired
    private TreinoService treinoService;

    @GetMapping
    public List<TreinoResponseDTO> listarTodos() {
        return treinoService.listarTodos();
    }

    @GetMapping("/{id}")
    public TreinoResponseDTO buscarPorId(@PathVariable Long id) {
        return treinoService.buscarPorId(id);
    }

    @PostMapping("/criar")
    @ResponseStatus(HttpStatus.CREATED)
    public TreinoResponseDTO criar(@Valid @RequestBody TreinoRequestDTO dto) {
        return treinoService.criar(dto);
    }

    @PutMapping("/atualizar/{id}")
    public TreinoResponseDTO atualizar(@PathVariable Long id, @RequestBody TreinoRequestDTO dto) {
        return treinoService.atualizar(id, dto);
    }

    @DeleteMapping("/deletar/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        treinoService.deletar(id);
    }
}