# Projeto de Teste de Mutação — Java + PIT

> Projeto de exemplo desenvolvido para o Trabalho 1 da disciplina de
> **Verificação e Validação de Software** — PUCRS 2026/1.

## Sobre o projeto

Este projeto demonstra o uso de **testes de mutação** para avaliar a
efetividade de testes automatizados. Utilizamos a ferramenta
[PIT (PITest)](https://pitest.org), a principal ferramenta de teste de
mutação para Java, integrada via Maven.

---

## Pré-requisitos

Antes de começar, certifique-se de ter instalado:

| Ferramenta | Versão mínima | Como verificar          |
|------------|---------------|--------------------------|
| Java (JDK) | 17            | `java -version`          |
| Maven      | 3.8           | `mvn -version`           |

Se não tiver o Maven instalado, você pode usar o wrapper incluso:
- Linux/Mac: `./mvnw` no lugar de `mvn`
- Windows: `mvnw.cmd` no lugar de `mvn`

---

## Estrutura do projeto

```
projeto-mutacao/
├── pom.xml                          ← Configuração Maven + plugin PIT
└── src/
    ├── main/java/com/exemplo/
    │   └── Calculadora.java          ← Código sendo testado
    └── test/java/com/exemplo/
        ├── CalculadoraTest.java      ← VERSÃO 1: testes fracos (use primeiro)
        └── CalculadoraTest_v2.java   ← VERSÃO 2: testes melhorados
```

---

## Como executar

### 1. Clonar o repositório

```bash
git clone https://github.com/SEU_USUARIO/projeto-mutacao.git
cd projeto-mutacao
```

### 2. Rodar os testes normais

```bash
mvn test
```

Todos os testes devem passar. Você verá `BUILD SUCCESS` no final.

### 3. Rodar o teste de mutação com PIT

```bash
mvn org.pitest:pitest-maven:mutationCoverage
```

O PIT vai:
1. Compilar o projeto
2. Gerar os mutantes automaticamente
3. Executar a suíte de testes contra cada mutante
4. Gerar um relatório HTML

### 4. Ver o relatório

Após a execução, abra no navegador:

```
target/pit-reports/index.html
```

---

## Roteiro de demonstração (para o vídeo)

### Passo 1 — Testes fracos (CalculadoraTest.java)

O arquivo `CalculadoraTest.java` contém testes propositalmente fracos.
Eles passam normalmente, mas têm lacunas importantes.

**Rode os testes normais:**
```bash
mvn test
# Resultado: BUILD SUCCESS — todos os testes passam
```

**Rode o PIT:**
```bash
mvn org.pitest:pitest-maven:mutationCoverage
```

**Abra o relatório** em `target/pit-reports/index.html` e observe:
- Mutation score baixo (provavelmente abaixo de 70%)
- Vários mutantes sobreviventes destacados em **vermelho**

**Exemplo de mutante sobrevivente** para mostrar no vídeo:

No método `isPositivo`, o PIT vai trocar:
```java
// Original
return n > 0;

// Mutante gerado pelo PIT
return n >= 0;  // ← nenhum teste pega isso!
```

O teste `testIsPositivoComPositivo()` não detecta essa mutação porque
`isPositivo(5)` retorna `true` em ambos os casos. A lacuna é o valor `0`.

---

### Passo 2 — Testes melhorados (CalculadoraTest_v2.java)

Renomeie os arquivos para ativar a versão melhorada:

**Linux/Mac:**
```bash
mv src/test/java/com/exemplo/CalculadoraTest.java \
   src/test/java/com/exemplo/CalculadoraTest_v1_fraco.java

mv src/test/java/com/exemplo/CalculadoraTest_v2.java \
   src/test/java/com/exemplo/CalculadoraTest.java
```

**Windows:**
```cmd
rename src\test\java\com\exemplo\CalculadoraTest.java CalculadoraTest_v1_fraco.java
rename src\test\java\com\exemplo\CalculadoraTest_v2.java CalculadoraTest.java
```

**Rode o PIT novamente:**
```bash
mvn org.pitest:pitest-maven:mutationCoverage
```

Abra o relatório novamente e compare:
- Mutation score mais alto
- Menos mutantes sobreviventes

**O teste que mata o mutante do `isPositivo`:**
```java
@Test
void testIsPositivoComZero() {
    // Com o mutante (n >= 0), isPositivo(0) retornaria TRUE.
    // Esse teste espera FALSE — então ele detecta a mutação e a mata!
    assertFalse(calc.isPositivo(0));
}
```

---

## Operadores de mutação usados

Os operadores configurados no `pom.xml` são:

| Operador               | O que faz                                         | Exemplo                |
|------------------------|---------------------------------------------------|------------------------|
| `CONDITIONALS_BOUNDARY`| Altera limites de condicionais                    | `>` → `>=`             |
| `NEGATE_CONDITIONALS`  | Inverte condicionais                              | `==` → `!=`            |
| `MATH`                 | Substitui operadores aritméticos                  | `+` → `-`              |
| `INCREMENTS`           | Inverte incrementos/decrementos                   | `i++` → `i--`          |
| `INVERT_NEGS`          | Inverte negações numéricas                        | `-a` → `a`             |
| `RETURN_VALS`          | Altera valores de retorno                         | `return true` → `false`|
| `VOID_METHOD_CALLS`    | Remove chamadas de métodos void                   | remove `list.clear()`  |

---

## Entendendo o relatório do PIT

| Cor no relatório | Significado                                      |
|------------------|--------------------------------------------------|
| 🟢 Verde          | Mutante **morto** — seu teste detectou a falha   |
| 🔴 Vermelho       | Mutante **sobreviveu** — lacuna nos seus testes  |
| 🟡 Amarelo        | Mutante não coberto pelo conjunto de testes      |

**Mutation Score** = (mutantes mortos / total de mutantes) × 100%

Um score acima de 80% é considerado bom na maioria dos projetos.

---

## Referências

DEMILLO, R. A.; LIPTON, R. J.; SAYWARD, F. G. Hints on test data
selection: help for the practicing programmer. **Computer**, v. 11, n. 4,
p. 34–41, abr. 1978. Disponível em:
https://ieeexplore.ieee.org/document/1646911. Acesso em: mai. 2026.

PITEST. **PIT mutation testing**. Disponível em: https://pitest.org.
Acesso em: mai. 2026.
