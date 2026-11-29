/*
 * Exercício [4] - Ordenação por Balde (Bucket Sort) adaptada para inteiros,
 *                 com ordenação por inserção feita sobre listas encadeadas
 *
 * Autores: João Munhoz
 *          Tiago Saraçol
 */

import java.util.Arrays;

public class BucketSortInteiros {

    /** Nó de lista simplesmente encadeada. */
    private static class No {
        int valor;
        No prox;
        No(int valor) { this.valor = valor; }
    }

    /**
     * ORDENA-POR-BALDE adaptado para inteiros.
     *
     * O algoritmo original supõe chaves reais em [0, 1) e usa o balde
     * floor(n * A[i]). Para inteiros quaisquer (inclusive negativos)
     * normalizamos cada valor pelo intervalo [min, max]:
     *
     *     balde = (A[i] - min) * n / (max - min + 1)
     *
     * Isso dá sempre um índice entre 0 e n-1 e preserva a ordem: valores
     * menores nunca caem num balde posterior ao de valores maiores. Usamos
     * long no cálculo para não estourar quando o intervalo é grande.
     */
    public static void bucketSort(int[] A) {
        int n = A.length;
        if (n <= 1) return;

        int min = A[0], max = A[0];
        for (int v : A) {
            if (v < min) min = v;
            if (v > max) max = v;
        }
        long intervalo = (long) max - min + 1;

        // linhas 1-3: B[0..n-1], cada posição uma lista vazia
        No[] B = new No[n];

        // linhas 4-5: insere cada A[i] (no início) da sua lista
        for (int v : A) {
            int b = (int) (((long) v - min) * n / intervalo);
            No novo = new No(v);
            novo.prox = B[b];
            B[b] = novo;
        }

        // linhas 6-7: ordena cada lista com ordenação por inserção
        for (int i = 0; i < n; i++) {
            B[i] = insercaoEmLista(B[i]);
        }

        // linhas 8-9: concatena as listas em ordem, gravando de volta em A
        int pos = 0;
        for (int i = 0; i < n; i++) {
            for (No p = B[i]; p != null; p = p.prox) {
                A[pos++] = p.valor;
            }
        }
    }

    /**
     * Ordenação por inserção sobre lista encadeada.
     *
     * Retira os nós da lista original um a um e insere cada um na posição
     * correta de uma nova lista já ordenada (só religando ponteiros, sem
     * deslocar elementos como no vetor). Usar "<=" na busca mantém a
     * ordenação estável.
     */
    public static No insercaoEmLista(No cabeca) {
        No ordenada = null;
        No atual = cabeca;
        while (atual != null) {
            No proximo = atual.prox;

            if (ordenada == null || atual.valor < ordenada.valor) {
                // insere no início
                atual.prox = ordenada;
                ordenada = atual;
            } else {
                // procura o último nó com valor <= atual.valor
                No p = ordenada;
                while (p.prox != null && p.prox.valor <= atual.valor) {
                    p = p.prox;
                }
                atual.prox = p.prox;
                p.prox = atual;
            }
            atual = proximo;
        }
        return ordenada;
    }

    // ------------------------------------------------------------------ testes
    public static void main(String[] args) {
        int[] exemplo = {78, 17, 39, 26, 72, 94, 21, 12, 23, 68};
        System.out.println("Antes : " + Arrays.toString(exemplo));
        bucketSort(exemplo);
        System.out.println("Depois: " + Arrays.toString(exemplo));

        Testes.executar("BucketSort inteiros", BucketSortInteiros::bucketSort);

        // Valores extremos de int, para garantir que não há estouro
        int[] extremos = {Integer.MAX_VALUE, 0, Integer.MIN_VALUE, -5, 5};
        bucketSort(extremos);
        System.out.println("Extremos: " + Arrays.toString(extremos));
    }
}
