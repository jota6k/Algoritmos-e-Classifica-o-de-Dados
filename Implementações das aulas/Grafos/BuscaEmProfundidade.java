import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * DFS - Busca em Profundidade (Cormen, 22.3) e Ordenação Topológica (22.4).
 * O(V + E).
 *
 * Registra para cada vértice o tempo de descoberta d[v] e de término f[v].
 * Se aparecer uma aresta de retorno (para um vértice CINZA, ainda na pilha
 * de recursão), o grafo orientado tem ciclo e não admite ordem topológica.
 * Ordem topológica = vértices em ordem decrescente de f[v].
 *
 * Autor: João Vitor Munhoz Teixeira
 */
public class BuscaEmProfundidade {

    private static final int BRANCO = 0, CINZA = 1, PRETO = 2;

    private final Grafo g;
    private final int[] cor;
    public final int[] d, f, pai;
    private int tempo;
    private boolean temCiclo;
    private final List<Integer> terminados = new ArrayList<>();

    public BuscaEmProfundidade(Grafo g) {
        this.g = g;
        int n = g.numVertices();
        cor = new int[n];
        d = new int[n];
        f = new int[n];
        pai = new int[n];
        Arrays.fill(pai, -1);
        for (int u = 0; u < n; u++)
            if (cor[u] == BRANCO) visita(u);
    }

    private void visita(int u) {
        cor[u] = CINZA;
        d[u] = ++tempo;
        for (Aresta a : g.adj(u)) {
            int v = a.destino;
            if (cor[v] == BRANCO) {
                pai[v] = u;
                visita(v);
            } else if (cor[v] == CINZA && g.ehOrientado()) {
                temCiclo = true;              // aresta de retorno
            }
        }
        cor[u] = PRETO;
        f[u] = ++tempo;
        terminados.add(u);
    }

    public boolean temCiclo() { return temCiclo; }

    /** Ordem topológica (só para grafos orientados acíclicos - DAG). */
    public List<Integer> ordemTopologica() {
        if (!g.ehOrientado() || temCiclo)
            throw new IllegalStateException("ordem topológica exige grafo orientado acíclico");
        List<Integer> ordem = new ArrayList<>(terminados);
        Collections.reverse(ordem);           // decrescente de f[v]
        return ordem;
    }
}
