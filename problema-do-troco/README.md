# Problema do troco: guloso × ótimo

Exercícios de algoritmos gulosos usando um conjunto de dados clássico do problema do troco
(dados de John Burkardt, veja `dados/LEIAME.md`).

**O problema:** dado um valor e um conjunto de moedas (com quantas quiser de cada), formar o valor
usando o **menor número de moedas possível**.

**A pergunta deste repositório:** quando a estratégia gulosa ("pegue sempre a maior moeda que cabe")
dá a resposta certa, e quando ela erra?

## O que tem aqui

```
dados/            os 6 problemas do dataset (valor, moedas e solução ótima)
src/Troco.java    ← VOCÊ EDITA ESTE: 5 exercícios com "A FAZER"
src/Dataset.java  lê os arquivos da pasta dados (não precisa mexer)
src/Testes.java   os testes (não precisa mexer)
testar.bat        roda os testes no Windows
testar.sh         roda os testes no Linux/Mac
```

## Abrir no editor

Abra a pasta `problema-do-troco` no **VS Code** (com a extensão *Extension Pack for Java*) ou no **IntelliJ**.

Você só edita **um arquivo**: `src/Troco.java`. Nele estão as 5 funções com
`throw new UnsupportedOperationException("A FAZER");` — apague essa linha e escreva o seu código no lugar.

## Testar

Precisa de Java 17 ou mais novo. No terminal, dentro da pasta `problema-do-troco`:

```powershell
.\testar.bat 1      # compila e roda os testes do exercício 1
.\testar.bat        # todos os exercícios
```

(No Linux/Mac: `./testar.sh 1` e `./testar.sh`.)

Cada teste aparece como `[OK]`, `[ERRO]` (mostrando o esperado e o que o seu código devolveu) ou `[A FAZER]`.
Quando o exercício 1 estiver todo `[OK]`, passe para `.\testar.bat 2`, e assim por diante.

## Os exercícios

| # | Função em `Troco.java` | O que treina |
|---|---|---|
| 1 | `totalDeMoedas`, `formaOAlvo` | ler o dataset e conferir as soluções dos arquivos |
| 2 | `guloso` | o algoritmo guloso; ver em quais problemas ele erra |
| 3 | `minimoDeMoedas` | a resposta ótima com programação dinâmica |
| 4 | `menorContraexemplo` | achar automaticamente o menor valor em que o guloso erra |
| 5 | `ehCanonico` (desafio) | decidir se um sistema de moedas é "seguro" para o guloso |

Quando o exercício 2 passar, os testes mostram uma tabela comparando o guloso com a resposta ótima
nos 6 problemas. Olhe com atenção: o guloso acerta menos do que parece.

## Perguntas para responder (escreva no fim deste README)

1. No **p05** o guloso nem consegue formar o valor 100, mas existe solução. Por que ele trava?
2. No **p06** não existe solução. Por que nenhum algoritmo consegue formar 43 com moedas de 6, 9 e 20?
3. Com as moedas do real, o guloso sempre acerta? Como o exercício 5 ajuda a responder?
4. Qual é a complexidade (Big O) do guloso e da programação dinâmica? Quando vale a pena usar cada um?

## Soluções

As soluções estão no branch **`solucoes`**. Tente resolver antes de olhar!

```bash
git checkout solucoes   # ver as soluções
git checkout main       # voltar aos exercícios
```

## Para ir além

- Cormen, 3ª ed.: Problema 16-1 (*Coin changing*).
- LeetCode 322 (*Coin Change*) e 518 (*Coin Change II*).
- Dataset original: https://people.math.sc.edu/Burkardt/datasets/change_making/change_making.html
