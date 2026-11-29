/*
 * Exercício [3] - QuickSort com pivô pela mediana de três
 *
 * Autores: João Munhoz
 *          Tiago Saraçol
 */

import java.util.Arrays;

public class QuickSortMediana3 {

    /** QUICKSORT(A, p, r) — estrutura idêntica à vista em aula. */
    public static void quickSort(int[] A, int p, int r) {
        if (p < r) {
            int q = particiona(A, p, r);   // divide em torno do pivô A[q]
            quickSort(A, p, q - 1);        // ordena o lado baixo
            quickSort(A, q + 1, r);        // ordena o lado alto
        }
    }

    public static void quickSort(int[] A) {
        quickSort(A, 0, A.length - 1);
    }

    /**
     * Escolhe o índice da mediana entre A[p], A[meio] e A[r].
     */
    private static int medianaDeTres(int[] A, int p, int r) {
        int meio = p + (r - p) / 2;
        int a = A[p], b = A[meio], c = A[r];

        if ((a <= b && b <= c) || (c <= b && b <= a)) return meio;
        if ((b <= a && a <= c) || (c <= a && a <= b)) return p;
        return r;
    }

    /**
     * PARTICIONA modificado.
     *
     * A única mudança em relação ao algoritmo da aula está no início: a
     * mediana dos três é trocada para a posição r. A partir daí o
     * particionamento é exatamente o mesmo (pivô x = A[r]).
     */
    public static int particiona(int[] A, int p, int r) {
        int m = medianaDeTres(A, p, r);
        trocar(A, m, r);                   // mediana passa a ser o pivô

        int x = A[r];                      // o pivô
        int i = p - 1;                     // índice mais alto do lado baixo
        for (int j = p; j <= r - 1; j++) { // processa cada elemento, menos o pivô
            if (A[j] <= x) {               // pertence ao lado baixo?
                i++;
                trocar(A, i, j);
            }
        }
        trocar(A, i + 1, r);               // pivô logo à direita do lado baixo
        return i + 1;                      // novo índice do pivô
    }

    private static void trocar(int[] A, int i, int j) {
        int aux = A[i];
        A[i] = A[j];
        A[j] = aux;
    }

    // ------------------------------------------------------------------ testes
    public static void main(String[] args) {
        int[] exemplo = {2, 8, 7, 1, 3, 5, 6, 4};
        System.out.println("Antes : " + Arrays.toString(exemplo));
        quickSort(exemplo);
        System.out.println("Depois: " + Arrays.toString(exemplo));

        Testes.executar("QuickSort mediana de 3", QuickSortMediana3::quickSort);

        // Vetor já ordenado é o pior caso do pivô fixo A[r] (O(n^2) e
        // recursão de profundidade n). Com mediana de três vira o melhor caso.
        int[] ordenado = new int[100_000];
        for (int i = 0; i < ordenado.length; i++) ordenado[i] = i;
        long ini = System.nanoTime();
        quickSort(ordenado);
        System.out.printf("Vetor já ordenado com n=100000: %d ms%n",
                (System.nanoTime() - ini) / 1_000_000);
    }
}
