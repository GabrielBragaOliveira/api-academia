/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.gabrielbragaoliveira.apiacademia.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 *
 * @author Aluno
 */
@Entity
@Table(name = "TB_ALUNO_TREINO_VINCULO")
public class AlunoTreinoVinculo {

    @EmbeddedId
    private AlunoTreinoVinculoId id = new AlunoTreinoVinculoId();

    @ManyToOne
    @MapsId("alunoId")
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    @ManyToOne
    @MapsId("treinoId")
    @JoinColumn(name = "treino_id")
    private Treino treino;

    private LocalDateTime dataAssociacao;

    public AlunoTreinoVinculoId getId() {
        return id;
    }

    public void setId(AlunoTreinoVinculoId id) {
        this.id = id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public Treino getTreino() {
        return treino;
    }

    public void setTreino(Treino treino) {
        this.treino = treino;
    }

    public LocalDateTime getDataAssociacao() {
        return dataAssociacao;
    }

    public void setDataAssociacao(LocalDateTime dataAssociacao) {
        this.dataAssociacao = dataAssociacao;
    }

    
}