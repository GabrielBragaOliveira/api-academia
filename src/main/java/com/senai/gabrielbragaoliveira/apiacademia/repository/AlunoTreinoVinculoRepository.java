/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.repository;

import com.senai.gabrielbragaoliveira.apiacademia.entity.AlunoTreinoVinculo;
import com.senai.gabrielbragaoliveira.apiacademia.entity.AlunoTreinoVinculoId;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Aluno
 */
@Repository
public interface AlunoTreinoVinculoRepository extends JpaRepository<AlunoTreinoVinculo, AlunoTreinoVinculoId> {

    List<AlunoTreinoVinculo> findByAlunoId(Long alunoId);

    List<AlunoTreinoVinculo> findByTreinoId(Long treinoId);
}