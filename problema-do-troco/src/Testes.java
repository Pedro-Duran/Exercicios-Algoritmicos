import java.util.Arrays;
import java.util.function.Supplier;

/**
 * Testes dos exercícios. Você NÃO precisa mexer neste arquivo.
 *
 * Rodar todos:        java -cp out Testes
 * Rodar só um (ex. 2): java -cp out Testes 2
 */
public class Testes {

    private static int ok = 0, erros = 0, aFazer = 0;
    private static final int[] REAL = {1, 5, 10, 25, 50, 100};

    public static void main(String[] args) {
        String so = args.length > 0 ? args[0] : "todos";
        if (so.equals("todos") || so.equals("1")) exercicio1();
        if (so.equals("todos") || so.equals("2")) exercicio2();
        if (so.equals("todos") || so.equals("3")) exercicio3();
        if (so.equals("todos") || so.equals("4")) exercicio4();
        if (so.equals("todos") || so.equals("5")) exercicio5();
        System.out.printf("%nResultado: %d ok, %d com erro, %d a fazer.%n", ok, erros, aFazer);
        if (erros == 0 && aFazer == 0) System.out.println("Tudo certo!");
    }

    // ------------------------------------------------------------------
    static void exercicio1() {
        titulo("Exercício 1: conferir uma solução");
        checar("totalDeMoedas({1,0,2,1,1,0})", 5, () -> Troco.totalDeMoedas(new int[]{1, 0, 2, 1, 1, 0}));
        checar("totalDeMoedas({0,0,0})", 0, () -> Troco.totalDeMoedas(new int[]{0, 0, 0}));
        checar("formaOAlvo(96, moedas do real, {1,0,2,1,1,0})", true, () -> Troco.formaOAlvo(96, REAL, new int[]{1, 0, 2, 1, 1, 0}));
        checar("formaOAlvo(95, moedas do real, {1,0,2,1,1,0})", false, () -> Troco.formaOAlvo(95, REAL, new int[]{1, 0, 2, 1, 1, 0}));
        checar("formaOAlvo com quantidade negativa", false, () -> Troco.formaOAlvo(5, new int[]{1, 5}, new int[]{10, -1}));
        int[] esperado = {4, 5, 2, 2, 6};
        for (int i = 0; i < 5; i++) {
            Dataset.Problema p = Dataset.ler(Dataset.IDS[i]);
            int total = esperado[i];
            checar(p.id() + ": a solução do arquivo forma o alvo " + p.alvo(), true, () -> Troco.formaOAlvo(p.alvo(), p.moedas(), p.solucao()));
            checar(p.id() + ": a solução do arquivo usa " + total + " moedas", total, () -> Troco.totalDeMoedas(p.solucao()));
        }
    }

    // ------------------------------------------------------------------
    static void exercicio2() {
        titulo("Exercício 2: o algoritmo guloso");
        checar("guloso(68, moedas do real)", new int[]{3, 1, 1, 0, 1, 0}, () -> Troco.guloso(68, REAL));
        checar("guloso(0, moedas do real)", new int[]{0, 0, 0, 0, 0, 0}, () -> Troco.guloso(0, REAL));
        checar("guloso(7, {2}) trava", null, () -> Troco.guloso(7, new int[]{2}));
        int[][] esperado = {
                {2, 0, 1, 0, 2}, {1, 0, 2, 1, 1, 0}, {0, 0, 0, 1, 1, 0, 1}, {2, 0, 1}, null, null};
        for (int i = 0; i < 6; i++) {
            Dataset.Problema p = Dataset.ler(Dataset.IDS[i]);
            int[] e = esperado[i];
            checar(p.id() + ": guloso(" + p.alvo() + ", " + Arrays.toString(p.moedas()) + ")", e, () -> Troco.guloso(p.alvo(), p.moedas()));
        }
        tabelaGulosoVsOtimo();
    }

    // ------------------------------------------------------------------
    static void exercicio3() {
        titulo("Exercício 3: a resposta ótima");
        checar("minimoDeMoedas(0, {1,3,4})", 0, () -> Troco.minimoDeMoedas(0, new int[]{1, 3, 4}));
        checar("minimoDeMoedas(6, {1,3,4})", 2, () -> Troco.minimoDeMoedas(6, new int[]{1, 3, 4}));
        checar("minimoDeMoedas(7, {2}) é impossível", -1, () -> Troco.minimoDeMoedas(7, new int[]{2}));
        checar("minimoDeMoedas(100, moedas do real)", 1, () -> Troco.minimoDeMoedas(100, REAL));
        for (Dataset.Problema p : Dataset.todos()) {
            int esperado = p.temSolucao() ? Arrays.stream(p.solucao()).sum() : -1;
            checar(p.id() + ": mínimo para " + p.alvo() + (p.temSolucao() ? "" : " (impossível)"), esperado,
                    () -> Troco.minimoDeMoedas(p.alvo(), p.moedas()));
        }
    }

    // ------------------------------------------------------------------
    static void exercicio4() {
        titulo("Exercício 4: caçar o contraexemplo");
        checar("menorContraexemplo({1,3,4}, 20)", 6, () -> Troco.menorContraexemplo(new int[]{1, 3, 4}, 20));
        checar("menorContraexemplo(moedas do real, 300)", -1, () -> Troco.menorContraexemplo(REAL, 300));
        int[] esperado = {10, -1, 96, 6, 32, 12};
        for (int i = 0; i < 6; i++) {
            Dataset.Problema p = Dataset.ler(Dataset.IDS[i]);
            int e = esperado[i];
            checar(p.id() + ": menorContraexemplo(" + Arrays.toString(p.moedas()) + ", 200)", e,
                    () -> Troco.menorContraexemplo(p.moedas(), 200));
        }
    }

    // ------------------------------------------------------------------
    static void exercicio5() {
        titulo("Exercício 5 (desafio): o sistema é canônico?");
        checar("moedas do real {1,5,10,25,50,100}", true, () -> Troco.ehCanonico(REAL));
        checar("euro em centavos {1,2,5,10,20,50,100,200}", true, () -> Troco.ehCanonico(new int[]{1, 2, 5, 10, 20, 50, 100, 200}));
        checar("{1,2}", true, () -> Troco.ehCanonico(new int[]{1, 2}));
        checar("p01 {1,4,5,8,11}", false, () -> Troco.ehCanonico(new int[]{1, 4, 5, 8, 11}));
        checar("p03 antigo britânico", false, () -> Troco.ehCanonico(new int[]{1, 2, 6, 12, 24, 48, 60}));
        checar("p04 {1,3,4}", false, () -> Troco.ehCanonico(new int[]{1, 3, 4}));
    }

    // ------------------------------------------------------------------
    /** Só aparece quando o guloso e o ótimo já funcionam: compara os dois nos 6 problemas. */
    static void tabelaGulosoVsOtimo() {
        try {
            System.out.println("\n  Problema | Troco | Guloso usa | Ótimo usa | Guloso acertou?");
            for (Dataset.Problema p : Dataset.todos()) {
                int[] g = Troco.guloso(p.alvo(), p.moedas());
                String gs = g == null ? "travou" : String.valueOf(Troco.totalDeMoedas(g));
                String os = p.temSolucao() ? String.valueOf(Arrays.stream(p.solucao()).sum()) : "impossível";
                boolean acertou = (g == null && !p.temSolucao())
                        || (g != null && p.temSolucao() && Troco.totalDeMoedas(g) == Arrays.stream(p.solucao()).sum());
                System.out.printf("  %-8s | %5d | %-10s | %-9s | %s%n", p.id(), p.alvo(), gs, os, acertou ? "sim" : "NÃO");
            }
        } catch (UnsupportedOperationException e) {
            // ainda falta implementar algo
        }
    }

    private static void titulo(String t) {
        System.out.println("\n=== " + t + " ===");
    }

    private static void checar(String nome, Object esperado, Supplier<Object> calculo) {
        try {
            Object obtido = calculo.get();
            boolean igual = (esperado instanceof int[] a && obtido instanceof int[] b) ? Arrays.equals(a, b)
                    : (esperado == null ? obtido == null : esperado.equals(obtido));
            if (igual) {
                ok++;
                System.out.println("  [OK]      " + nome);
            } else {
                erros++;
                System.out.println("  [ERRO]    " + nome + "\n            esperado: " + texto(esperado) + "   obtido: " + texto(obtido));
            }
        } catch (UnsupportedOperationException e) {
            aFazer++;
            System.out.println("  [A FAZER] " + nome);
        } catch (RuntimeException e) {
            erros++;
            System.out.println("  [ERRO]    " + nome + "\n            exceção: " + e);
        }
    }

    private static String texto(Object o) {
        return o instanceof int[] a ? Arrays.toString(a) : String.valueOf(o);
    }
}
