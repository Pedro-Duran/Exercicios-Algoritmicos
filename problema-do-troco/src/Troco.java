/**
 * PROBLEMA DO TROCO
 *
 * Aqui ficam as funções que você vai implementar. Troque cada
 *     throw new UnsupportedOperationException("A FAZER");
 * pelo seu código e rode os testes (veja o README).
 *
 * Convenção usada em todo o arquivo:
 *  - "moedas" vem em ordem CRESCENTE, como nos arquivos pNN_w.txt. Ex.: {1, 5, 10, 25, 50, 100}
 *  - uma "contagem" é um vetor do mesmo tamanho de "moedas" dizendo quantas de cada moeda usar.
 *    Ex.: com moedas {1, 5, 10, 25, 50, 100}, a contagem {1, 0, 2, 1, 1, 0} significa
 *         1x1 + 2x10 + 1x25 + 1x50 = 96, usando 5 moedas no total.
 *  - há quantas moedas você quiser de cada tipo.
 */
public class Troco {

    // =====================================================================
    // EXERCÍCIO 1 (aquecimento): conferir uma solução
    // =====================================================================

    /** Quantas moedas a contagem usa no total. Ex.: {1, 0, 2, 1, 1, 0} -> 5 */
    public static int totalDeMoedas(int[] contagem) {
        int total = 0;
        for (int c : contagem) total += c;
        return total;
    }

    /**
     * A contagem forma exatamente o alvo?
     * Ex.: alvo 96, moedas {1, 5, 10, 25, 50, 100}, contagem {1, 0, 2, 1, 1, 0} -> true
     * Devolva false também se algum número da contagem for negativo.
     */
    public static boolean formaOAlvo(int alvo, int[] moedas, int[] contagem) {
        int soma = 0;
        for (int i = 0; i < moedas.length; i++) {
            if (contagem[i] < 0) return false;
            soma += contagem[i] * moedas[i];
        }
        return soma == alvo;
    }

    // =====================================================================
    // EXERCÍCIO 2: o algoritmo guloso
    // =====================================================================

    /**
     * Troco guloso: a cada passo, pegue a MAIOR moeda que ainda cabe no que falta.
     * Devolva a contagem usada.
     * Se o guloso travar (sobrar um valor que nenhuma moeda consegue completar), devolva null.
     *
     * Ex.: alvo 68, moedas {1, 5, 10, 25, 50, 100} -> {3, 1, 1, 0, 1, 0}  (50 + 10 + 5 + 1 + 1 + 1)
     * Dica: percorra "moedas" de trás para frente.
     */
    public static int[] guloso(int alvo, int[] moedas) {
        int[] contagem = new int[moedas.length];
        int falta = alvo;
        for (int i = moedas.length - 1; i >= 0; i--) {   // da maior para a menor
            contagem[i] = falta / moedas[i];               // quantas dessa moeda cabem
            falta -= contagem[i] * moedas[i];
        }
        return falta == 0 ? contagem : null;               // sobrou algo: o guloso travou
    }

    // =====================================================================
    // EXERCÍCIO 3: a resposta ótima (programação dinâmica)
    // =====================================================================

    /**
     * O MENOR número de moedas que forma o alvo, ou -1 se for impossível.
     *
     * Ideia (programação dinâmica): crie um vetor melhor[0..alvo], onde melhor[v] é o mínimo
     * de moedas para formar v. melhor[0] = 0. Para cada v de 1 até alvo:
     *     melhor[v] = 1 + o menor melhor[v - m], entre as moedas m <= v
     * Complexidade: O(alvo x número de moedas).
     */
    public static int minimoDeMoedas(int alvo, int[] moedas) {
        final int INFINITO = Integer.MAX_VALUE;
        int[] melhor = new int[alvo + 1];
        java.util.Arrays.fill(melhor, INFINITO);
        melhor[0] = 0;
        for (int v = 1; v <= alvo; v++) {
            for (int m : moedas) {
                if (m <= v && melhor[v - m] != INFINITO) {
                    melhor[v] = Math.min(melhor[v], melhor[v - m] + 1);
                }
            }
        }
        return melhor[alvo] == INFINITO ? -1 : melhor[alvo];
    }

    // =====================================================================
    // EXERCÍCIO 4: caçar o contraexemplo
    // =====================================================================

    /**
     * O MENOR valor v, de 1 até limite, em que o guloso erra:
     * ou usa mais moedas que o mínimo, ou trava (devolve null) mesmo havendo solução.
     * Devolva -1 se o guloso acertar todos os valores até o limite.
     *
     * Use as funções dos exercícios 1 a 3.
     * Ex.: moedas {1, 3, 4} -> 6   (guloso: 4 + 1 + 1; ótimo: 3 + 3)
     */
    public static int menorContraexemplo(int[] moedas, int limite) {
        for (int v = 1; v <= limite; v++) {
            int otimo = minimoDeMoedas(v, moedas);
            if (otimo == -1) continue;                     // impossível para todo mundo: não conta
            int[] g = guloso(v, moedas);
            if (g == null || totalDeMoedas(g) > otimo) return v;
        }
        return -1;
    }

    // =====================================================================
    // EXERCÍCIO 5 (desafio): o sistema de moedas é "canônico"?
    // =====================================================================

    /**
     * Um sistema de moedas é CANÔNICO se o guloso dá a resposta ótima para QUALQUER valor.
     *
     * Parece impossível testar "qualquer valor", mas existe um resultado conhecido
     * (Kozen e Zaks, 1994): se o sistema tem a moeda 1 e o guloso falha em algum valor,
     * então ele já falha em algum valor MENOR que (maior moeda + segunda maior moeda).
     *
     * Use esse limite e o exercício 4. Considere que "moedas" sempre contém o 1 e tem pelo menos 2 moedas.
     */
    public static boolean ehCanonico(int[] moedas) {
        int n = moedas.length;
        int limite = moedas[n - 1] + moedas[n - 2] - 1;    // basta testar abaixo desse valor
        return menorContraexemplo(moedas, limite) == -1;
    }
}
