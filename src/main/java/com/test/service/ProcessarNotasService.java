package com.test.service;

import com.test.model.Aluno;

public class ProcessarNotasService {
    private Aluno aluno;

    public ProcessarNotasService(Aluno aluno) {
        this.aluno = aluno;
    }

    public double calcularMedia() {
        double soma = 0;
        int quantidadeNotas = aluno.getNotas().size();

        for (double nota : aluno.getNotas().values()) {
            soma += nota;
        }

        return quantidadeNotas > 0 ? soma / quantidadeNotas : 0;
    }

    public String verificarAprovacao() {
        double media = calcularMedia();
        if (media >= 7.0) {
            return "Aprovado";
        } else if (media >= 4.0) {
            return "Segunda Oportunidade";
        } else {
            return "Reprovado";
        }
    }
}