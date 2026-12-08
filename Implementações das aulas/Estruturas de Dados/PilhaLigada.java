/**
 * Pilha implementada sobre a ListaLigada (reuso por composição):
 * o topo é o início da lista, então empilha/desempilha são O(1).
 *
 * Autor: João Vitor Munhoz Teixeira
 */
public class PilhaLigada<T> implements Pilha<T> {

    private final ListaLigada<T> lista = new ListaLigada<>();

    @Override public void empilha(T dado)  { lista.insereNoInicio(dado); }
    @Override public T desempilha()        { return lista.removeDoInicio(); }
    @Override public T topo()              { return lista.primeiro(); }
    @Override public boolean estaVazia()   { return lista.estaVazia(); }
    @Override public int tamanho()         { return lista.tamanho(); }

    @Override public String toString()     { return "topo " + lista; }
}
