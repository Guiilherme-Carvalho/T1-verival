package com.exemplo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * VERSÃO 1 — Testes intencionalmente fracos.
 *
 * Esses testes passam normalmente com "mvn test", mas apresentam
 * lacunas que serão reveladas pelo PIT (teste de mutação).
 *
 * Use esta versão primeiro para mostrar mutantes sobreviventes.
 * Depois substitua por CalculadoraTest_v2 para mostrar a melhora.
 *
 * Para usar: renomeie este arquivo para CalculadoraTest.java
 */
public class CalculadoraTest {

    private Calculadora calc;

    @BeforeEach
    void setUp() {
        calc = new Calculadora();
    }

    // -------------------------------------------------------
    // somar — apenas um caso feliz
    // LACUNA: não testa com zero, negativos nem o resultado real
    // -------------------------------------------------------
    @Test
    @DisplayName("somar deve retornar algum resultado")
    void testSomar() {
        int resultado = calc.somar(2, 3);
        // BUG INTENCIONAL: só verifica que não lança exceção.
        // Não verifica o valor! O PIT vai detectar isso.
        assertNotNull(resultado);
    }

    // -------------------------------------------------------
    // subtrair — verifica o valor, mas só um caso
    // LACUNA: não testa com negativos nem com iguais
    // -------------------------------------------------------
    @Test
    @DisplayName("subtrair deve funcionar com positivos")
    void testSubtrair() {
        assertEquals(3, calc.subtrair(5, 2));
    }

    // -------------------------------------------------------
    // isPositivo — não testa o valor zero!
    // LACUNA: o mutante (n >= 0) vai sobreviver
    // -------------------------------------------------------
    @Test
    @DisplayName("isPositivo deve retornar true para número positivo")
    void testIsPositivoComPositivo() {
        assertTrue(calc.isPositivo(5));
    }

    @Test
    @DisplayName("isPositivo deve retornar false para número negativo")
    void testIsPositivoComNegativo() {
        assertFalse(calc.isPositivo(-3));
    }

    // -------------------------------------------------------
    // dividir — só o caminho feliz
    // LACUNA: não testa divisão por zero
    // -------------------------------------------------------
    @Test
    @DisplayName("dividir deve retornar resultado correto")
    void testDividir() {
        assertEquals(4, calc.dividir(8, 2));
    }

    // -------------------------------------------------------
    // maior — apenas um caso
    // LACUNA: não testa quando são iguais nem quando b > a
    // -------------------------------------------------------
    @Test
    @DisplayName("maior deve retornar o maior número")
    void testMaior() {
        assertEquals(10, calc.maior(10, 5));
    }
}
