/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.entity;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author Aluno
 */
@Embeddable
public class AlunoTreinoVinculoId implements Serializable {

    private Long alunoId;
    private Long treinoId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AlunoTreinoVinculoId)) return false;
        AlunoTreinoVinculoId that = (AlunoTreinoVinculoId) o;
        return Objects.equals(alunoId, that.alunoId) &&
               Objects.equals(treinoId, that.treinoId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(alunoId, treinoId);
    }

    public Long getAlunoId() {
        return alunoId;
    }

    public void setAlunoId(Long alunoId) {
        this.alunoId = alunoId;
    }

    public Long getTreinoId() {
        return treinoId;
    }

    public void setTreinoId(Long treinoId) {
        this.treinoId = treinoId;
    }
    
    
    
}
