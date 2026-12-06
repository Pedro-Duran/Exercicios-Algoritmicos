import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Lê os problemas da pasta "dados". Você NÃO precisa mexer neste arquivo.
 */
public class Dataset {

    /** Um problema do troco: o valor a formar, as moedas disponíveis e (se existir) a solução ótima. */
    public record Problema(String id, int alvo, int[] moedas, int[] solucao) {
        public boolean temSolucao() {
            return solucao != null;
        }
    }

    public static final String[] IDS = {"p01", "p02", "p03", "p04", "p05", "p06"};

    public static Problema ler(String id) {
        Path pasta = acharPastaDados();
        int alvo = lerNumeros(pasta.resolve(id + "_c.txt"))[0];
        int[] moedas = lerNumeros(pasta.resolve(id + "_w.txt"));
        Path s = pasta.resolve(id + "_s.txt");
        int[] solucao = Files.exists(s) ? lerNumeros(s) : null;
        return new Problema(id, alvo, moedas, solucao);
    }

    public static List<Problema> todos() {
        List<Problema> lista = new ArrayList<>();
        for (String id : IDS) lista.add(ler(id));
        return lista;
    }

    private static int[] lerNumeros(Path arquivo) {
        try {
            return Files.readAllLines(arquivo).stream()
                    .map(String::trim)
                    .filter(l -> !l.isEmpty() && !l.startsWith("#"))
                    .mapToInt(Integer::parseInt)
                    .toArray();
        } catch (IOException e) {
            throw new IllegalStateException("Não consegui ler " + arquivo.toAbsolutePath(), e);
        }
    }

    private static Path acharPastaDados() {
        for (Path p : new Path[]{Path.of("dados"), Path.of("../dados")}) {
            if (Files.isDirectory(p)) return p;
        }
        throw new IllegalStateException("Pasta 'dados' não encontrada. Rode os testes a partir da pasta do repositório.");
    }
}
