/**
 * Aresta (u, v) com peso w. Em grafos não orientados a mesma aresta aparece
 * na lista de adjacência dos dois extremos.
 *
 * Autor: João Vitor Munhoz Teixeira
 */
public class Aresta implements Comparable<Aresta> {
    public final int origem, destino;
    public final double peso;

    public Aresta(int origem, int destino, double peso) {
        this.origem = origem;
        this.destino = destino;
        this.peso = peso;
    }

    /** Ordena por peso (usado no Kruskal). */
    @Override
    public int compareTo(Aresta o) { return Double.compare(peso, o.peso); }

    @Override
    public String toString() { return origem + "-" + destino + " (" + fmt(peso) + ")"; }

    static String fmt(double x) {
        return x == Math.rint(x) ? String.valueOf((long) x) : String.valueOf(x);
    }
}
