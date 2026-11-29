/*
 * Exercício [1] - ShakeSort (Bubblesort bidirecional / "coqueteleira")
 *
 * Autores: João Munhoz
 *          Tiago Saraçol
 */

import java.util.Arrays;

public class ShakeSort {

    /**
     * Ordena o vetor A em ordem crescente usando ShakeSort.
     *
     * A cada iteração do laço externo são feitas duas varreduras:
     *  - esquerda -> direita: leva a maior chave do intervalo para o fim;
     *  - direita -> esquerda: leva a menor chave do intervalo para o início.
     *
     * Assim como no Bubblesort de Azeredo, guardamos em k a posição da última
     * troca de cada varredura: tudo além dela já está na posição definitiva,
     * então os limites esq/dir encolhem o máximo possível a cada passada.
     */
    public static void shakeSort(int[] A) {
        int esq = 0;              // primeira posição ainda não ordenada
        int dir = A.length - 1;   // última posição ainda não ordenada
        int k = 0;                // posição da última troca
        boolean troca = true;

        while (troca && esq < dir) {
            // Varredura da esquerda para a direita
            troca = false;
            for (int i = esq; i < dir; i++) {
                if (A[i] > A[i + 1]) {
                    swap(A, i, i + 1);
                    k = i;
                    troca = true;
                }
            }
            if (!troca) break;    // nenhuma troca: vetor já ordenado
            dir = k;              // de k+1 em diante já está no lugar

            // Varredura da direita para a esquerda
            troca = false;
            for (int i = dir; i > esq; i--) {
                if (A[i - 1] > A[i]) {
                    swap(A, i - 1, i);
                    k = i;
                    troca = true;
                }
            }
            esq = k;              // antes de k já está no lugar
        }
    }

    private static void swap(int[] A, int i, int j) {
        int aux = A[i];
        A[i] = A[j];
        A[j] = aux;
    }

    // ------------------------------------------------------------------ testes
    public static void main(String[] args) {
        int[] exemplo = {44, 55, 12, 42, 94, 18, 6, 67};
        System.out.println("Antes : " + Arrays.toString(exemplo));
        shakeSort(exemplo);
        System.out.println("Depois: " + Arrays.toString(exemplo));

        Testes.executar("ShakeSort", ShakeSort::shakeSort);
    }
}
