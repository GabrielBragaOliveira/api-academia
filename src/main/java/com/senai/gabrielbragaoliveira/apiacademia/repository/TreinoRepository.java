/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.repository;

import com.senai.gabrielbragaoliveira.apiacademia.entity.Treino;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Aluno
 */
@Repository
public interface TreinoRepository extends JpaRepository<Treino, Long> {

    Optional<Treino> findById(Long id);

    @Query("SELECT t FROM Treino t LEFT JOIN FETCH t.vinculos WHERE t.id = :id")
    Optional<Treino> findByIdComVinculos(@Param("id") Long id);
}
