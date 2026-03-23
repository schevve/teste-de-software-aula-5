package com.test.model;

import java.util.Map;

public class Aluno {
    private String nome;
    private Map<Integer, Double> notas;

    public Aluno(String nome) {
        this.nome = nome;
        this.notas = new java.util.HashMap<>();
    }

    public void adicionarNota(int prova, double nota) {
        if (nota >= 0 && nota <= 10) {
            notas.put(prova, nota);
            return;
        }
        System.out.println("Nota inválida: " + nota);
    }

    public String getNome() {
        return nome;
    }

    public Map<Integer, Double> getNotas() {
        return notas;
    }
}
