/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.controller;

import com.senai.gabrielbragaoliveira.apiacademia.dto.PlanoRequestDTO;
import com.senai.gabrielbragaoliveira.apiacademia.dto.PlanoResponseDTO;
import com.senai.gabrielbragaoliveira.apiacademia.service.PlanoService;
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
@RequestMapping("/api/v1/planos")
public class PlanoController {

    @Autowired
    private PlanoService planoService;

    @GetMapping
    public List<PlanoResponseDTO> listarTodos() {
        return planoService.listarTodos();
    }

    @GetMapping("/{id}")
    public PlanoResponseDTO buscarPorId(@PathVariable Long id) {
        return planoService.buscarPorId(id);
    }

    @PostMapping("/criar")
    @ResponseStatus(HttpStatus.CREATED)
    public PlanoResponseDTO criar(@Valid @RequestBody PlanoRequestDTO dto) {
        return planoService.criar(dto);
    }

    @PutMapping("/atualizar/{id}")
    public PlanoResponseDTO atualizar(@PathVariable Long id, @Valid @RequestBody PlanoRequestDTO dto) {
        return planoService.atualizar(id, dto);
    }

    @DeleteMapping("/deletar/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        planoService.deletar(id);
    }
}
