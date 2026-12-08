/**
 * Interface de pilha (LIFO) parametrizada 📚<T>.
 *
 * Autor: João Vitor Munhoz Teixeira
 */
public interface Pilha<T> {
    void empilha(T dado);
    T desempilha();     // lança ListaVaziaException se vazia
    T topo();           // lança ListaVaziaException se vazia
    boolean estaVazia();
    int tamanho();
}
