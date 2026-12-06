# Dados: problema do troco (CHANGE_MAKING)

Dados de **John Burkardt**, copiados de
https://people.math.sc.edu/Burkardt/datasets/change_making/change_making.html
e distribuídos lá sob a licença GNU LGPL. Créditos ao autor.

Cada problema `pNN` tem até três arquivos, um número por linha:

| Arquivo | Conteúdo |
|---|---|
| `pNN_c.txt` | o valor do troco (o "alvo") |
| `pNN_w.txt` | as moedas disponíveis, em ordem crescente (há quantas quiser de cada) |
| `pNN_s.txt` | a solução ótima: quantas moedas de cada tipo, na mesma ordem do `_w` |

| Problema | Moedas | Troco | Observação do autor |
|---|---|---|---|
| p01 | 1, 4, 5, 8, 11 | 29 | |
| p02 | 1, 5, 10, 25, 50, 100 | 96 | moedas dos EUA |
| p03 | 1, 2, 6, 12, 24, 48, 60 | 96 | antigo sistema britânico; o guloso não acha o mínimo |
| p04 | 1, 3, 4 | 6 | caso simples em que o guloso falha |
| p05 | 16, 17, 23, 24, 39, 40 | 100 | baseado num quebra-cabeça de arco e flecha de Sam Loyd |
| p06 | 6, 9, 20 | 43 | impossível de formar (problema dos "Chicken McNuggets"); não tem `_s` |
