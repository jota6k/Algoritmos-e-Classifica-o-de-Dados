/**
 * Fila (FIFO) parametrizada, também sobre a ListaLigada:
 * entra no fim e sai do início, ambos O(1).
 *
 * Autor: João Vitor Munhoz Teixeira
 */
public class Fila<T> {

    private final ListaLigada<T> lista = new ListaLigada<>();

    public void enfileira(T dado)  { lista.insereNoFim(dado); }
    public T desenfileira()        { return lista.removeDoInicio(); }
    public T frente()              { return lista.primeiro(); }
    public boolean estaVazia()     { return lista.estaVazia(); }
    public int tamanho()           { return lista.tamanho(); }

    @Override public String toString() { return "frente " + lista; }
}
