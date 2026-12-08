import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Árvore Geradora Mínima - algoritmo de Kruskal (Cormen, 23.2). O(E lg E).
 *
 * Percorre as arestas em ordem crescente de peso e aceita cada uma que não
 * forme ciclo (extremos em componentes diferentes do UnionFind).
 *
 * Autor: João Vitor Munhoz Teixeira
 */
public class Kruskal {

    public final List<Aresta> arvore = new ArrayList<>();
    public double pesoTotal;

    public Kruskal(Grafo g) {
        if (g.ehOrientado()) throw new IllegalArgumentException("AGM exige grafo não orientado");
        List<Aresta> ordenadas = new ArrayList<>(g.arestas());
        Collections.sort(ordenadas);
        UnionFind uf = new UnionFind(g.numVertices());
        for (Aresta a : ordenadas) {
            if (uf.une(a.origem, a.destino)) {   // não forma ciclo
                arvore.add(a);
                pesoTotal += a.peso;
            }
        }
    }
}
