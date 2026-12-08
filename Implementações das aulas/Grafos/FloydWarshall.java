/**
 * Caminhos mínimos entre TODOS os pares - Floyd-Warshall (Cormen, 25.2).
 * O(V^3), com matriz de predecessores para reconstruir os caminhos.
 *
 * d[i][j] na iteração k = menor caminho de i a j usando só os vértices
 * 0..k como intermediários. Aceita pesos negativos (sem ciclos negativos;
 * se houver, algum d[i][i] fica < 0).
 *
 * Autor: João Vitor Munhoz Teixeira
 */
public class FloydWarshall {

    public final double[][] dist;
    public final int[][] pred;     // pred[i][j] = vértice anterior a j no caminho i -> j

    public FloydWarshall(Grafo g) {
        int n = g.numVertices();
        dist = g.matrizDePesos();
        pred = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                pred[i][j] = (i != j && dist[i][j] < Double.POSITIVE_INFINITY) ? i : -1;

        for (int k = 0; k < n; k++)
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                        pred[i][j] = pred[k][j];
                    }
    }

    public boolean temCicloNegativo() {
        for (int i = 0; i < dist.length; i++) if (dist[i][i] < 0) return true;
        return false;
    }

    public String caminho(Grafo g, int i, int j) {
        if (i == j) return g.rotulo(i);
        if (pred[i][j] < 0) return "(sem caminho)";
        return caminho(g, i, pred[i][j]) + " -> " + g.rotulo(j);
    }

    public String matriz() {
        StringBuilder sb = new StringBuilder();
        for (double[] linha : dist) {
            for (double x : linha)
                sb.append(String.format("%5s", x == Double.POSITIVE_INFINITY ? "inf" : Aresta.fmt(x)));
            sb.append("\n");
        }
        return sb.toString();
    }
}
