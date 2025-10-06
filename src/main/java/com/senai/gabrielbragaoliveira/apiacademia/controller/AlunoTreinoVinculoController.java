/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.controller;

import com.senai.gabrielbragaoliveira.apiacademia.dto.AlunoTreinoVinculoRequestDTO;
import com.senai.gabrielbragaoliveira.apiacademia.dto.AlunoTreinoVinculoResponseDTO;
import com.senai.gabrielbragaoliveira.apiacademia.entity.AlunoTreinoVinculo;
import com.senai.gabrielbragaoliveira.apiacademia.mapper.AlunoTreinoVinculoMapper;
import com.senai.gabrielbragaoliveira.apiacademia.service.AlunoTreinoVinculoService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Aluno
 */
@RestController
@RequestMapping("/api/v1/vinculos")
public class AlunoTreinoVinculoController {

    private final AlunoTreinoVinculoService service;
    private final AlunoTreinoVinculoMapper mapper;

    @Autowired
    public AlunoTreinoVinculoController(AlunoTreinoVinculoService service, AlunoTreinoVinculoMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public ResponseEntity<List<AlunoTreinoVinculoResponseDTO>> listarTodos() {
        List<AlunoTreinoVinculoResponseDTO> dtos = service.listarTodos()
                .stream()
                .map(mapper::toResponseDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{alunoId}/{treinoId}")
    public ResponseEntity<AlunoTreinoVinculoResponseDTO> buscarPorId(
            @PathVariable Long alunoId,
            @PathVariable Long treinoId) {

        return service.buscarPorId(alunoId, treinoId)
                .map(v -> ResponseEntity.ok(mapper.toResponseDTO(v)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/associar")
    public ResponseEntity<AlunoTreinoVinculoResponseDTO> associarTreino(@Valid @RequestBody AlunoTreinoVinculoRequestDTO dto) {

        AlunoTreinoVinculo vinculo = mapper.toEntity(dto);
        AlunoTreinoVinculo salvo = service.salvar(vinculo);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponseDTO(salvo));
    }

    @DeleteMapping("/remover/{alunoId}/{treinoId}")
    public ResponseEntity<Void> removerVinculo(
            @PathVariable Long alunoId,
            @PathVariable Long treinoId) {

        service.removerVinculo(alunoId, treinoId);
        return ResponseEntity.noContent().build();
    }
}
