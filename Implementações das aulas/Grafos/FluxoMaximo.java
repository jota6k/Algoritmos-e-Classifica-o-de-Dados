import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/**
 * Fluxo máximo em redes - Ford-Fulkerson com busca em largura, ou seja,
 * Edmonds-Karp (Cormen, 26.2). O(V·E^2).
 *
 * Usa matriz de capacidades residuais. Enquanto existir um caminho
 * aumentante de s a t na rede residual (achado por BFS), empurra por ele
 * o gargalo (menor capacidade residual do caminho).
 * Ao final, os vértices alcançáveis a partir de s na rede residual formam o
 * lado S do corte mínimo (teorema fluxo máximo / corte mínimo).
 *
 * Autor: João Vitor Munhoz Teixeira
 */
public class FluxoMaximo {

    public final double valor;
    public final double[][] fluxo;
    public final boolean[] ladoS;   // corte mínimo (S, T)

    public FluxoMaximo(Grafo g, int s, int t) {
        int n = g.numVertices();
        double[][] residual = new double[n][n];
        for (Aresta a : g.arestas()) {
            residual[a.origem][a.destino] += a.peso;
            if (!g.ehOrientado()) residual[a.destino][a.origem] += a.peso;
        }
        double[][] cap = new double[n][n];
        for (int i = 0; i < n; i++) cap[i] = residual[i].clone();

        double total = 0;
        int[] pai = new int[n];
        while (bfs(residual, s, t, pai)) {
            double gargalo = Double.POSITIVE_INFINITY;
            for (int v = t; v != s; v = pai[v])
                gargalo = Math.min(gargalo, residual[pai[v]][v]);
            for (int v = t; v != s; v = pai[v]) {
                residual[pai[v]][v] -= gargalo;
                residual[v][pai[v]] += gargalo;   // permite "desfazer" fluxo
            }
            total += gargalo;
        }
        valor = total;

        fluxo = new double[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                fluxo[i][j] = Math.max(0, cap[i][j] - residual[i][j]);

        ladoS = new boolean[n];
        Arrays.fill(pai, -1);
        bfs(residual, s, -1, pai);
        for (int v = 0; v < n; v++) ladoS[v] = v == s || pai[v] != -1;
    }

    /** BFS na rede residual; devolve true se alcançou t. */
    private static boolean bfs(double[][] residual, int s, int t, int[] pai) {
        Arrays.fill(pai, -1);
        pai[s] = s;
        Queue<Integer> fila = new ArrayDeque<>();
        fila.add(s);
        while (!fila.isEmpty()) {
            int u = fila.remove();
            for (int v = 0; v < residual.length; v++) {
                if (pai[v] == -1 && residual[u][v] > 1e-12) {
                    pai[v] = u;
                    if (v == t) return true;
                    fila.add(v);
                }
            }
        }
        if (t < 0) pai[s] = -1;
        return false;
    }
}
