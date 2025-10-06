/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.repository;

import com.senai.gabrielbragaoliveira.apiacademia.entity.Aluno;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Aluno
 */
@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long> {
     Optional<Aluno> findById(Long id);
     Optional<Aluno> findByCpf(String cpf);

}
