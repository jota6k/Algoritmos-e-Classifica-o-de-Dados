import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Lista simplesmente ligada parametrizada (classe genérica) ▢<T> -> ▢<T>.
 *
 * Mantém referências para o primeiro e o último nó, de modo que inserir no
 * início ou no fim custa O(1). Remoções/consultas inválidas lançam exceções.
 *
 * Autor: João Vitor Munhoz Teixeira
 */
public class ListaLigada<T> implements Iterable<T> {

    private static class No<T> {
        T dado;
        No<T> prox;
        No(T dado) { this.dado = dado; }
    }

    private No<T> primeiro;
    private No<T> ultimo;
    private int tamanho;

    public boolean estaVazia() { return tamanho == 0; }
    public int tamanho()       { return tamanho; }

    /** Insere no início: O(1). */
    public void insereNoInicio(T dado) {
        No<T> novo = new No<>(dado);
        novo.prox = primeiro;
        primeiro = novo;
        if (ultimo == null) ultimo = novo;
        tamanho++;
    }

    /** Insere no fim: O(1) graças à referência "ultimo". */
    public void insereNoFim(T dado) {
        No<T> novo = new No<>(dado);
        if (estaVazia()) primeiro = novo;
        else             ultimo.prox = novo;
        ultimo = novo;
        tamanho++;
    }

    /** Remove e devolve o primeiro elemento: O(1). */
    public T removeDoInicio() {
        if (estaVazia()) throw new ListaVaziaException("lista vazia");
        T dado = primeiro.dado;
        primeiro = primeiro.prox;
        if (primeiro == null) ultimo = null;
        tamanho--;
        return dado;
    }

    /** Remove e devolve o último elemento: O(n), precisa achar o penúltimo. */
    public T removeDoFim() {
        if (estaVazia()) throw new ListaVaziaException("lista vazia");
        T dado = ultimo.dado;
        if (primeiro == ultimo) {
            primeiro = ultimo = null;
        } else {
            No<T> p = primeiro;
            while (p.prox != ultimo) p = p.prox;
            p.prox = null;
            ultimo = p;
        }
        tamanho--;
        return dado;
    }

    /** Remove a primeira ocorrência de "dado". Devolve true se removeu. O(n). */
    public boolean remove(T dado) {
        No<T> anterior = null, atual = primeiro;
        while (atual != null && !iguais(atual.dado, dado)) {
            anterior = atual;
            atual = atual.prox;
        }
        if (atual == null) return false;
        if (anterior == null) primeiro = atual.prox;
        else                  anterior.prox = atual.prox;
        if (atual == ultimo) ultimo = anterior;
        tamanho--;
        return true;
    }

    public T primeiro() {
        if (estaVazia()) throw new ListaVaziaException("lista vazia");
        return primeiro.dado;
    }

    public T ultimo() {
        if (estaVazia()) throw new ListaVaziaException("lista vazia");
        return ultimo.dado;
    }

    /** Elemento da posição i (0 = primeiro): O(n). */
    public T get(int i) {
        if (i < 0 || i >= tamanho) throw new IndexOutOfBoundsException("posição " + i);
        No<T> p = primeiro;
        for (int k = 0; k < i; k++) p = p.prox;
        return p.dado;
    }

    public boolean contem(T dado) {
        for (T x : this) if (iguais(x, dado)) return true;
        return false;
    }

    private static boolean iguais(Object a, Object b) {
        return a == null ? b == null : a.equals(b);
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private No<T> p = primeiro;
            public boolean hasNext() { return p != null; }
            public T next() {
                if (p == null) throw new NoSuchElementException();
                T d = p.dado;
                p = p.prox;
                return d;
            }
        };
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (No<T> p = primeiro; p != null; p = p.prox) {
            sb.append(p.dado);
            if (p.prox != null) sb.append(" -> ");
        }
        return sb.append("]").toString();
    }
}
