import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * Caminhos mínimos de única fonte - Dijkstra (Cormen, 24.3). O((V+E) lg V).
 *
 * Exige pesos NÃO negativos: quando um vértice sai da fila de prioridades,
 * sua distância já é definitiva (por isso ele é "fechado").
 *
 * Autor: João Vitor Munhoz Teixeira
 */
public class Dijkstra {

    public final double[] dist;
    public final int[] pai;

    public Dijkstra(Grafo g, int s) {
        int n = g.numVertices();
        for (Aresta a : g.arestas())
            if (a.peso < 0) throw new IllegalArgumentException("Dijkstra não aceita peso negativo: " + a);

        dist = new double[n];
        pai = new int[n];
        boolean[] fechado = new boolean[n];
        Arrays.fill(dist, Double.POSITIVE_INFINITY);
        Arrays.fill(pai, -1);
        dist[s] = 0;

        PriorityQueue<double[]> fila = new PriorityQueue<>((a, b) -> Double.compare(a[0], b[0]));
        fila.add(new double[]{0, s});
        while (!fila.isEmpty()) {
            int u = (int) fila.poll()[1];
            if (fechado[u]) continue;           // entrada desatualizada
            fechado[u] = true;
            for (Aresta a : g.adj(u)) {
                int v = a.destino;
                if (dist[u] + a.peso < dist[v]) {   // RELAX
                    dist[v] = dist[u] + a.peso;
                    pai[v] = u;
                    fila.add(new double[]{dist[v], v});
                }
            }
        }
    }
}
