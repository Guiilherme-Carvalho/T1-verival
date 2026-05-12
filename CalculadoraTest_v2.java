package com.exemplo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * VERSÃO 2 — Testes melhorados após análise dos mutantes sobreviventes.
 *
 * Cada melhoria está comentada com "MELHORIA:" explicando qual mutante
 * sobrevivente foi eliminado.
 *
 * Para usar no vídeo:
 *   1. Substitua o conteúdo de CalculadoraTest.java por este.
 *   2. Rode o PIT novamente e mostre o mutation score subindo.
 */
public class CalculadoraTest_v2 {

    private Calculadora calc;

    @BeforeEach
    void setUp() {
        calc = new Calculadora();
    }

    // -------------------------------------------------------
    // somar
    // MELHORIA: agora verifica o valor exato do resultado
    // -------------------------------------------------------
    @Test
    @DisplayName("somar: resultado correto com positivos")
    void testSomarPositivos() {
        assertEquals(5, calc.somar(2, 3));
    }

    @Test
    @DisplayName("somar: resultado correto com zero")
    void testSomarComZero() {
        assertEquals(7, calc.somar(7, 0));
    }

    @Test
    @DisplayName("somar: resultado correto com negativos")
    void testSomarNegativos() {
        assertEquals(-1, calc.somar(-3, 2));
    }

    // -------------------------------------------------------
    // subtrair
    // MELHORIA: cobre mais casos (negativos, resultado zero)
    // -------------------------------------------------------
    @Test
    @DisplayName("subtrair: resultado correto com positivos")
    void testSubtrairPositivos() {
        assertEquals(3, calc.subtrair(5, 2));
    }

    @Test
    @DisplayName("subtrair: resultado zero quando iguais")
    void testSubtrairIguais() {
        assertEquals(0, calc.subtrair(4, 4));
    }

    @Test
    @DisplayName("subtrair: resultado negativo")
    void testSubtrairResultadoNegativo() {
        assertEquals(-3, calc.subtrair(2, 5));
    }

    // -------------------------------------------------------
    // multiplicar
    // -------------------------------------------------------
    @Test
    @DisplayName("multiplicar: resultado correto")
    void testMultiplicar() {
        assertEquals(12, calc.multiplicar(3, 4));
    }

    @Test
    @DisplayName("multiplicar por zero deve retornar zero")
    void testMultiplicarPorZero() {
        assertEquals(0, calc.multiplicar(5, 0));
    }

    // -------------------------------------------------------
    // dividir
    // MELHORIA: testa divisão por zero (lança exceção)
    // -------------------------------------------------------
    @Test
    @DisplayName("dividir: resultado correto")
    void testDividir() {
        assertEquals(4, calc.dividir(8, 2));
    }

    @Test
    @DisplayName("dividir por zero deve lançar IllegalArgumentException")
    void testDividirPorZero() {
        assertThrows(IllegalArgumentException.class, () -> calc.dividir(10, 0));
    }

    // -------------------------------------------------------
    // isPositivo
    // MELHORIA: agora testa com zero — elimina o mutante (n >= 0)
    // -------------------------------------------------------
    @Test
    @DisplayName("isPositivo: true para número positivo")
    void testIsPositivoComPositivo() {
        assertTrue(calc.isPositivo(5));
    }

    @Test
    @DisplayName("isPositivo: false para número negativo")
    void testIsPositivoComNegativo() {
        assertFalse(calc.isPositivo(-3));
    }

    @Test
    @DisplayName("isPositivo: false para zero (zero NÃO é positivo)")
    void testIsPositivoComZero() {
        // ESTE TESTE é o que mata o mutante (n >= 0)!
        // Com a mutação aplicada, isPositivo(0) retornaria true — e este
        // teste pegaria isso.
        assertFalse(calc.isPositivo(0));
    }

    // -------------------------------------------------------
    // maior
    // MELHORIA: cobre quando b > a e quando são iguais
    // -------------------------------------------------------
    @Test
    @DisplayName("maior: retorna a quando a > b")
    void testMaiorAMaiorQueB() {
        assertEquals(10, calc.maior(10, 5));
    }

    @Test
    @DisplayName("maior: retorna b quando b > a")
    void testMaiorBMaiorQueA() {
        assertEquals(9, calc.maior(3, 9));
    }

    @Test
    @DisplayName("maior: retorna b quando iguais")
    void testMaiorIguais() {
        assertEquals(4, calc.maior(4, 4));
    }

    // -------------------------------------------------------
    // fatorial
    // -------------------------------------------------------
    @Test
    @DisplayName("fatorial de 0 deve ser 1")
    void testFatorialZero() {
        assertEquals(1, calc.fatorial(0));
    }

    @Test
    @DisplayName("fatorial de 1 deve ser 1")
    void testFatorialUm() {
        assertEquals(1, calc.fatorial(1));
    }

    @Test
    @DisplayName("fatorial de 5 deve ser 120")
    void testFatorialCinco() {
        assertEquals(120, calc.fatorial(5));
    }

    @Test
    @DisplayName("fatorial de negativo deve lançar exceção")
    void testFatorialNegativo() {
        assertThrows(IllegalArgumentException.class, () -> calc.fatorial(-1));
    }
}
