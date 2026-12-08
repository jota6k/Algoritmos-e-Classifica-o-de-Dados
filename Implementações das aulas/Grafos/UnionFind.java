/**
 * Conjuntos disjuntos (Cormen, cap. 21) com união por posto e compressão de
 * caminho. Usado pelo Kruskal para saber se uma aresta forma ciclo.
 *
 * Autor: João Vitor Munhoz Teixeira
 */
public class UnionFind {
    private final int[] pai, posto;

    public UnionFind(int n) {
        pai = new int[n];
        posto = new int[n];
        for (int i = 0; i < n; i++) pai[i] = i;   // MAKE-SET
    }

    /** FIND-SET com compressão de caminho. */
    public int encontra(int x) {
        if (pai[x] != x) pai[x] = encontra(pai[x]);
        return pai[x];
    }

    /** UNION por posto; devolve false se x e y já estavam no mesmo conjunto. */
    public boolean une(int x, int y) {
        int rx = encontra(x), ry = encontra(y);
        if (rx == ry) return false;
        if (posto[rx] < posto[ry]) { int t = rx; rx = ry; ry = t; }
        pai[ry] = rx;
        if (posto[rx] == posto[ry]) posto[rx]++;
        return true;
    }
}
