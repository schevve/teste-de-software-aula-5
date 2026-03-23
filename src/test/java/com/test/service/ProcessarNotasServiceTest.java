package com.test.service;

import static org.junit.Assert.assertEquals;

import org.junit.Test;
import com.test.model.Aluno;

public class ProcessarNotasServiceTest {
    private Aluno aluno = new Aluno("João");

    @Test
    public void testReprovado() {
        aluno.adicionarNota(1, 3.0);
        aluno.adicionarNota(2, 4.0);
        ProcessarNotasService service = new ProcessarNotasService(aluno);
        double media = service.calcularMedia();
        assertEquals(3.5, media, 0.01);
        assertEquals("Reprovado", service.verificarAprovacao());
    }

    @Test
    public void testSegundaOportunidade() {
        aluno.adicionarNota(1, 5.0);
        aluno.adicionarNota(2, 6.0);
        ProcessarNotasService service = new ProcessarNotasService(aluno);
        double media = service.calcularMedia();
        assertEquals(5.5, media, 0.01);
        assertEquals("Segunda Oportunidade", service.verificarAprovacao());
    }

    @Test
    public void testAprovado() {
        aluno.adicionarNota(1, 8.0);
        aluno.adicionarNota(2, 9.0);
        ProcessarNotasService service = new ProcessarNotasService(aluno);
        double media = service.calcularMedia();
        assertEquals(8.5, media, 0.01);
        assertEquals("Aprovado", service.verificarAprovacao());
    }

}
