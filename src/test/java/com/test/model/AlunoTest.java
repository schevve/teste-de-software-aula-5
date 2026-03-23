package com.test.model;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class AlunoTest {
    private Aluno aluno = new Aluno("Maria");

    @Test
    public void testAdicionarNota() {
        aluno.adicionarNota(1, 7.5);
        aluno.adicionarNota(2, 8.0);

        assertEquals(2, aluno.getNotas().size());
        assertEquals(7.5, aluno.getNotas().get(1), 0.01);
        assertEquals(8.0, aluno.getNotas().get(2), 0.01);
    }

    @Test
    public void testGetNome() {
        assertEquals("Maria", aluno.getNome());
    }

    @Test
    public void testNotaOutOfRange() {
        aluno.adicionarNota(1, 11.0);
        assertEquals(null, aluno.getNotas().get(1));
    }
}
