import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/**
 * BFS - Busca em Largura (Cormen, 22.2). O(V + E).
 *
 * Visita os vértices em "ondas" a partir da origem usando uma FILA. Em grafo
 * sem pesos, dist[v] é o menor número de arestas de s até v.
 *
 * Autor: João Vitor Munhoz Teixeira
 */
public class BuscaEmLargura {

    public final int[] dist;   // -1 = inalcançável
    public final int[] pai;    // -1 = sem predecessor

    public BuscaEmLargura(Grafo g, int s) {
        int n = g.numVertices();
        dist = new int[n];
        pai = new int[n];
        Arrays.fill(dist, -1);   // "branco": ainda não descoberto
        Arrays.fill(pai, -1);

        Queue<Integer> fila = new ArrayDeque<>();
        dist[s] = 0;
        fila.add(s);
        while (!fila.isEmpty()) {
            int u = fila.remove();
            for (Aresta a : g.adj(u)) {
                int v = a.destino;
                if (dist[v] == -1) {          // descobre v
                    dist[v] = dist[u] + 1;
                    pai[v] = u;
                    fila.add(v);
                }
            }
        }
    }
}
