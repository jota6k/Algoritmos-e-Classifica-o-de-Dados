import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Árvore Geradora Mínima - algoritmo de Prim (Cormen, 23.2). O(E lg V).
 *
 * Cresce uma única árvore a partir de r; a cada passo adiciona o vértice de
 * fora da árvore ligado a ela pela aresta mais leve. A fila de prioridades
 * do Java não tem DECREASE-KEY, então inserimos o vértice de novo com a
 * chave menor e ignoramos as entradas antigas ao retirá-las ("lazy").
 *
 * Autor: João Vitor Munhoz Teixeira
 */
public class Prim {

    public final int[] pai;
    public final double[] chave;
    public double pesoTotal;

    public Prim(Grafo g, int r) {
        if (g.ehOrientado()) throw new IllegalArgumentException("AGM exige grafo não orientado");
        int n = g.numVertices();
        pai = new int[n];
        chave = new double[n];
        boolean[] naArvore = new boolean[n];
        Arrays.fill(pai, -1);
        Arrays.fill(chave, Double.POSITIVE_INFINITY);

        PriorityQueue<double[]> fila = new PriorityQueue<>((a, b) -> Double.compare(a[0], b[0]));
        chave[r] = 0;
        fila.add(new double[]{0, r});
        while (!fila.isEmpty()) {
            int u = (int) fila.poll()[1];
            if (naArvore[u]) continue;           // entrada desatualizada
            naArvore[u] = true;
            pesoTotal += chave[u];
            for (Aresta a : g.adj(u)) {
                int v = a.destino;
                if (!naArvore[v] && a.peso < chave[v]) {
                    chave[v] = a.peso;
                    pai[v] = u;
                    fila.add(new double[]{chave[v], v});
                }
            }
        }
    }

    public List<String> arestas(Grafo g) {
        List<String> r = new ArrayList<>();
        for (int v = 0; v < pai.length; v++)
            if (pai[v] >= 0) r.add(g.rotulo(pai[v]) + "-" + g.rotulo(v) + " (" + Aresta.fmt(chave[v]) + ")");
        return r;
    }
}
