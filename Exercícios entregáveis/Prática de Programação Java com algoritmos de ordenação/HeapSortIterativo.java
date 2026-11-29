/*
 * Exercício [2] - HeapSort com MAXIMIZA-HEAP iterativo (sem recursão)
 *
 * Autores: João Munhoz
 *          Tiago Saraçol
 */

import java.util.Arrays;

public class HeapSortIterativo {

    /*
     * Observação sobre índices: o pseudocódigo do Cormen usa vetor começando
     * em 1 (ESQUERDA(i) = 2i, DIREITA(i) = 2i+1). Em Java o vetor começa em 0,
     * então usamos ESQUERDA(i) = 2i+1 e DIREITA(i) = 2i+2.
     */

    private static int esquerda(int i) { return 2 * i + 1; }
    private static int direita(int i)  { return 2 * i + 2; }

    /**
     * MAXIMIZA-HEAP iterativo.
     *
     * Na versão recursiva, a linha 10 chama MAXIMIZA-HEAP(A, maior). Como essa
     * chamada é a última instrução (recursão de cauda), ela pode ser trocada
     * por "i = maior" dentro de um laço: o elemento continua descendo na
     * árvore até que seja maior que os dois filhos ou chegue a uma folha.
     *
     * @param tamHeap quantidade de elementos que fazem parte do heap
     */
    public static void maximizaHeap(int[] A, int i, int tamHeap) {
        while (true) {
            int l = esquerda(i);
            int r = direita(i);
            int maior;

            if (l < tamHeap && A[l] > A[i]) maior = l;
            else                            maior = i;

            if (r < tamHeap && A[r] > A[maior]) maior = r;

            if (maior == i) return;   // propriedade de heap restaurada

            trocar(A, i, maior);
            i = maior;                // substitui a chamada recursiva
        }
    }

    /** CONSTRÓI-MAX-HEAP: chama maximizaHeap dos nós internos até a raiz. */
    public static void constroiMaxHeap(int[] A, int n) {
        for (int i = n / 2 - 1; i >= 0; i--) {
            maximizaHeap(A, i, n);
        }
    }

    /** HEAPSORT(A, n) */
    public static void heapSort(int[] A) {
        int n = A.length;
        constroiMaxHeap(A, n);
        int tamHeap = n;
        for (int i = n - 1; i >= 1; i--) {
            trocar(A, 0, i);          // maior elemento vai para o fim
            tamHeap--;
            maximizaHeap(A, 0, tamHeap);
        }
    }

    private static void trocar(int[] A, int i, int j) {
        int aux = A[i];
        A[i] = A[j];
        A[j] = aux;
    }

    // ------------------------------------------------------------------ testes
    public static void main(String[] args) {
        int[] exemplo = {4, 1, 3, 2, 16, 9, 10, 14, 8, 7};
        System.out.println("Antes : " + Arrays.toString(exemplo));
        heapSort(exemplo);
        System.out.println("Depois: " + Arrays.toString(exemplo));

        Testes.executar("HeapSort iterativo", HeapSortIterativo::heapSort);
    }
}
