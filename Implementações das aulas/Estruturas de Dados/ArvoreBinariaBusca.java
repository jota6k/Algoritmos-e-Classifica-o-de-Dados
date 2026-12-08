import java.util.ArrayList;
import java.util.List;

/**
 * Árvore Binária de Busca parametrizada 🌳<T> (Cormen, cap. 12).
 *
 * Invariante: para todo nó x, as chaves da subárvore esquerda são < x.chave
 * e as da direita são > x.chave (chaves repetidas são ignoradas).
 * Busca, inserção e remoção custam O(h), onde h é a altura da árvore.
 *
 * Autor: João Vitor Munhoz Teixeira
 */
public class ArvoreBinariaBusca<T extends Comparable<T>> {

    private static class No<T> {
        T chave;
        No<T> esq, dir;
        No(T chave) { this.chave = chave; }
    }

    private No<T> raiz;
    private int tamanho;

    public int tamanho()       { return tamanho; }
    public boolean estaVazia() { return raiz == null; }

    /** Insere a chave; devolve false se ela já existia. */
    public boolean insere(T chave) {
        if (raiz == null) {
            raiz = new No<>(chave);
            tamanho++;
            return true;
        }
        No<T> x = raiz;
        while (true) {
            int c = chave.compareTo(x.chave);
            if (c == 0) return false;
            if (c < 0) {
                if (x.esq == null) { x.esq = new No<>(chave); break; }
                x = x.esq;
            } else {
                if (x.dir == null) { x.dir = new No<>(chave); break; }
                x = x.dir;
            }
        }
        tamanho++;
        return true;
    }

    /** TREE-SEARCH iterativo. */
    public boolean contem(T chave) {
        No<T> x = raiz;
        while (x != null) {
            int c = chave.compareTo(x.chave);
            if (c == 0) return true;
            x = c < 0 ? x.esq : x.dir;
        }
        return false;
    }

    public T minimo() {
        if (raiz == null) throw new ListaVaziaException("árvore vazia");
        No<T> x = raiz;
        while (x.esq != null) x = x.esq;
        return x.chave;
    }

    public T maximo() {
        if (raiz == null) throw new ListaVaziaException("árvore vazia");
        No<T> x = raiz;
        while (x.dir != null) x = x.dir;
        return x.chave;
    }

    /** Remove a chave; devolve false se ela não existia. */
    public boolean remove(T chave) {
        int antes = tamanho;
        raiz = remove(raiz, chave);
        return tamanho < antes;
    }

    /*
     * Três casos (Cormen, 12.3):
     *  1) nó sem filhos  -> simplesmente some;
     *  2) nó com 1 filho -> o filho ocupa o lugar dele;
     *  3) nó com 2 filhos -> copia o sucessor (mínimo da subárvore direita)
     *     para o nó e remove o sucessor da subárvore direita.
     */
    private No<T> remove(No<T> x, T chave) {
        if (x == null) return null;
        int c = chave.compareTo(x.chave);
        if (c < 0) {
            x.esq = remove(x.esq, chave);
        } else if (c > 0) {
            x.dir = remove(x.dir, chave);
        } else {
            tamanho--;
            if (x.esq == null) return x.dir;
            if (x.dir == null) return x.esq;
            No<T> suc = x.dir;
            while (suc.esq != null) suc = suc.esq;
            x.chave = suc.chave;
            tamanho++;                      // a remoção abaixo desconta de novo
            x.dir = remove(x.dir, suc.chave);
        }
        return x;
    }

    public int altura() { return altura(raiz); }

    private int altura(No<T> x) {
        if (x == null) return -1;           // árvore vazia tem altura -1
        return 1 + Math.max(altura(x.esq), altura(x.dir));
    }

    /** Percurso em ordem simétrica: devolve as chaves ordenadas. */
    public List<T> emOrdem() {
        List<T> saida = new ArrayList<>();
        emOrdem(raiz, saida);
        return saida;
    }

    private void emOrdem(No<T> x, List<T> saida) {
        if (x == null) return;
        emOrdem(x.esq, saida);
        saida.add(x.chave);
        emOrdem(x.dir, saida);
    }

    public List<T> preOrdem() {
        List<T> saida = new ArrayList<>();
        preOrdem(raiz, saida);
        return saida;
    }

    private void preOrdem(No<T> x, List<T> saida) {
        if (x == null) return;
        saida.add(x.chave);
        preOrdem(x.esq, saida);
        preOrdem(x.dir, saida);
    }

    @Override
    public String toString() { return emOrdem().toString(); }
}
