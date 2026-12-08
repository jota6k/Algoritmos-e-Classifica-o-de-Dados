import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Grafo representado por LISTAS DE ADJACÊNCIA (Cormen, 22.1), orientado ou
 * não, com pesos nas arestas. Os vértices são números 0..n-1, mas cada um
 * pode ter um rótulo ("s", "t", "a", ...) para facilitar a leitura.
 *
 * Listas de adjacência ocupam O(V + E) de memória e são a escolha natural
 * para grafos esparsos; a matriz de adjacência (O(V^2)) é gerada sob demanda
 * por matrizDePesos(), usada no Floyd-Warshall.
 *
 * Autor: João Vitor Munhoz Teixeira
 */
public class Grafo {

    private final int n;
    private final boolean orientado;
    private final List<List<Aresta>> adj = new ArrayList<>();
    private final List<Aresta> arestas = new ArrayList<>();
    private final String[] rotulos;
    private final Map<String, Integer> indice = new HashMap<>();

    /** Cria um grafo com os vértices de rótulos dados. */
    public Grafo(boolean orientado, String... rotulos) {
        this.n = rotulos.length;
        this.orientado = orientado;
        this.rotulos = rotulos.clone();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
            indice.put(rotulos[i], i);
        }
    }

    /** Cria um grafo com vértices 0..n-1 (rótulo = o próprio número). */
    public Grafo(boolean orientado, int n) {
        this(orientado, numeros(n));
    }

    private static String[] numeros(int n) {
        String[] r = new String[n];
        for (int i = 0; i < n; i++) r[i] = String.valueOf(i);
        return r;
    }

    public void adicionaAresta(int u, int v, double peso) {
        Aresta a = new Aresta(u, v, peso);
        adj.get(u).add(a);
        arestas.add(a);
        if (!orientado) adj.get(v).add(new Aresta(v, u, peso));
    }

    public void adicionaAresta(int u, int v) { adicionaAresta(u, v, 1); }

    public void adicionaAresta(String u, String v, double peso) {
        adicionaAresta(vertice(u), vertice(v), peso);
    }

    public void adicionaAresta(String u, String v) { adicionaAresta(u, v, 1); }

    public int numVertices()         { return n; }
    public boolean ehOrientado()     { return orientado; }
    public List<Aresta> adj(int u)   { return Collections.unmodifiableList(adj.get(u)); }
    /** Cada aresta uma vez só (mesmo em grafo não orientado). */
    public List<Aresta> arestas()    { return Collections.unmodifiableList(arestas); }
    public String rotulo(int v)      { return rotulos[v]; }

    public int vertice(String rotulo) {
        Integer v = indice.get(rotulo);
        if (v == null) throw new IllegalArgumentException("vértice inexistente: " + rotulo);
        return v;
    }

    /** Matriz de pesos: 0 na diagonal, +inf onde não há aresta. */
    public double[][] matrizDePesos() {
        double[][] w = new double[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                w[i][j] = i == j ? 0 : Double.POSITIVE_INFINITY;
        for (Aresta a : arestas) {
            w[a.origem][a.destino] = Math.min(w[a.origem][a.destino], a.peso);
            if (!orientado) w[a.destino][a.origem] = w[a.origem][a.destino];
        }
        return w;
    }

    /** Monta o caminho origem -> ... -> v a partir do vetor de predecessores. */
    public String caminho(int[] pai, int origem, int v) {
        if (v == origem) return rotulo(v);
        if (pai[v] < 0) return "(sem caminho)";
        return caminho(pai, origem, pai[v]) + " -> " + rotulo(v);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int u = 0; u < n; u++) {
            sb.append(rotulo(u)).append(": ");
            for (Aresta a : adj.get(u)) {
                sb.append(rotulo(a.destino));
                if (a.peso != 1) sb.append("(").append(Aresta.fmt(a.peso)).append(")");
                sb.append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
