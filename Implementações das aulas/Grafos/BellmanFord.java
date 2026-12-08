import java.util.Arrays;

/**
 * Caminhos mínimos de única fonte - Bellman-Ford (Cormen, 24.1). O(V·E).
 *
 * Aceita pesos negativos. Relaxa todas as arestas V-1 vezes; se depois
 * disso alguma aresta ainda puder ser relaxada, existe ciclo de peso
 * negativo alcançável a partir da origem.
 *
 * Autor: João Vitor Munhoz Teixeira
 */
public class BellmanFord {

    public final double[] dist;
    public final int[] pai;
    public final boolean semCicloNegativo;

    public BellmanFord(Grafo g, int s) {
        int n = g.numVertices();
        dist = new double[n];
        pai = new int[n];
        Arrays.fill(dist, Double.POSITIVE_INFINITY);   // INITIALIZE-SINGLE-SOURCE
        Arrays.fill(pai, -1);
        dist[s] = 0;

        for (int i = 1; i <= n - 1; i++) {
            boolean mudou = false;
            for (int u = 0; u < n; u++)
                for (Aresta a : g.adj(u))
                    if (relaxa(a)) mudou = true;
            if (!mudou) break;            // otimização: já convergiu
        }

        boolean ok = true;
        for (int u = 0; u < n; u++)
            for (Aresta a : g.adj(u))
                if (dist[u] + a.peso < dist[a.destino]) ok = false;
        semCicloNegativo = ok;
    }

    /** RELAX(u, v, w) */
    private boolean relaxa(Aresta a) {
        if (dist[a.origem] + a.peso < dist[a.destino]) {
            dist[a.destino] = dist[a.origem] + a.peso;
            pai[a.destino] = a.origem;
            return true;
        }
        return false;
    }
}
