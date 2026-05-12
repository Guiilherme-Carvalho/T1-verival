package com.exemplo;

/**
 * Classe simples de calculadora usada para demonstrar
 * o funcionamento de testes de mutação com PIT.
 */
public class Calculadora {

    /**
     * Soma dois números inteiros.
     */
    public int somar(int a, int b) {
        return a + b;
    }

    /**
     * Subtrai b de a.
     */
    public int subtrair(int a, int b) {
        return a - b;
    }

    /**
     * Multiplica dois números inteiros.
     */
    public int multiplicar(int a, int b) {
        return a * b;
    }

    /**
     * Divide a por b.
     * @throws IllegalArgumentException se b for zero.
     */
    public int dividir(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisão por zero não é permitida.");
        }
        return a / b;
    }

    /**
     * Verifica se um número é positivo (estritamente maior que zero).
     */
    public boolean isPositivo(int n) {
        return n > 0;
    }

    /**
     * Retorna o maior entre dois números.
     */
    public int maior(int a, int b) {
        if (a > b) {
            return a;
        }
        return b;
    }

    /**
     * Calcula o fatorial de n (n >= 0).
     * @throws IllegalArgumentException se n for negativo.
     */
    public long fatorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Fatorial não definido para negativos.");
        }
        long resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }
}
