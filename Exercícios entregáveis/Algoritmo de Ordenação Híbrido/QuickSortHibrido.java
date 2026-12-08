/*
 * Exercício - Algoritmo de Ordenação Híbrido (aula de 08/10/2026)
 *
 * QuickSort para subvetores grandes + InsertionSort quando o subvetor
 * fica "suficientemente pequeno" (tamanho <= LIMITE).
 *
 * Autor: João Vitor Munhoz Teixeira
 *
 * Como executar (nesta pasta):
 *     javac QuickSortHibrido.java
 *     java QuickSortHibrido
 */

import java.util.Arrays;
import java.util.Random;

public class QuickSortHibrido {

    /*
     * ESCOLHA DO LIMITE
     *
     * O InsertionSort é O(n^2), mas para n pequeno ele é mais rápido que o
     * QuickSort: não tem chamadas recursivas, faz poucas trocas (só desloca
     * elementos) e percorre o vetor de forma sequencial, o que aproveita bem
     * a cache. Já o QuickSort paga, em cada chamada, o custo da recursão e do
     * PARTICIONA mesmo quando o subvetor tem 2 ou 3 elementos.
     *
     * O main() deste arquivo mede o tempo médio do algoritmo híbrido para
     * vários valores de LIMITE (0 = QuickSort puro) em vetores aleatórios de
     * 1.000.000 inteiros. Uma execução na nossa máquina (JDK 25, Windows):
     *
     *     LIMITE    0     4     8    12    16    20    24    32    48    64   128
     *     ms      113    96    94    90    90    87    90    87    90    88    94
     *
     * Ou seja: qualquer limite entre ~12 e ~64 deixa o algoritmo cerca de
     * 20% mais rápido que o QuickSort puro; nessa faixa a curva é quase
     * plana (as diferenças ficam dentro da variação entre execuções). Com
     * 128 o tempo volta a subir, porque a parte quadrática do InsertionSort
     * começa a pesar. A literatura aponta a mesma região: Cormen et al.
     * (exercício 7.4-5) e Sedgewick & Wayne (Algorithms, 4ª ed., seção 2.3)
     * sugerem valores entre 5 e 15-20.
     *
     * Adotamos LIMITE = 16: está dentro do "vale" medido, perto do valor
     * sugerido na literatura, e escolher o menor valor do vale limita o
     * pior caso do InsertionSort (no máximo 16*15/2 = 120 comparações por
     * subvetor). Os números exatos variam de máquina para máquina; por isso
     * o experimento fica no próprio main(), para ser repetido.
     */
    public static final int LIMITE = 16;

    // ---------------------------------------------------------------- híbrido

    /** Ordena o vetor inteiro com o algoritmo híbrido. */
    public static void ordena(int[] A) {
        quickSortHibrido(A, 0, A.length - 1, LIMITE);
    }

    /**
     * QUICKSORT(A, p, r) da aula, com uma única mudança: se o subvetor
     * A[p..r] tem no máximo "limite" elementos, a recursão é interrompida e
     * o subvetor é ordenado pelo InsertionSort.
     */
    public static void quickSortHibrido(int[] A, int p, int r, int limite) {
        if (r - p + 1 <= limite) {          // subvetor pequeno
            insertionSort(A, p, r);
        } else if (p < r) {                 // igual ao QuickSort original
            int q = particiona(A, p, r);
            quickSortHibrido(A, p, q - 1, limite);
            quickSortHibrido(A, q + 1, r, limite);
        }
    }

    // ------------------------------------------- algoritmos originais da aula

    /** PARTICIONA(A, p, r) com pivô x = A[r] (Cormen, cap. 7). */
    public static int particiona(int[] A, int p, int r) {
        int x = A[r];
        int i = p - 1;
        for (int j = p; j <= r - 1; j++) {
            if (A[j] <= x) {
                i++;
                trocar(A, i, j);
            }
        }
        trocar(A, i + 1, r);
        return i + 1;
    }

    /**
     * ORDENA-POR-INSERÇÃO (Cormen, cap. 2), adaptado para ordenar apenas o
     * trecho A[p..r] em vez do vetor inteiro.
     */
    public static void insertionSort(int[] A, int p, int r) {
        for (int j = p + 1; j <= r; j++) {
            int chave = A[j];
            int i = j - 1;
            while (i >= p && A[i] > chave) {
                A[i + 1] = A[i];
                i--;
            }
            A[i + 1] = chave;
        }
    }

    private static void trocar(int[] A, int i, int j) {
        int aux = A[i];
        A[i] = A[j];
        A[j] = aux;
    }

    // ------------------------------------------------------------------ testes

    public static void main(String[] args) {
        // 1) Exemplo pequeno (cabe inteiro no InsertionSort)
        int[] exemplo = {2, 8, 7, 1, 3, 5, 6, 4};
        System.out.println("Antes : " + Arrays.toString(exemplo));
        ordena(exemplo);
        System.out.println("Depois: " + Arrays.toString(exemplo));

        // 2) Testes de corretude, comparando com Arrays.sort
        testarCorretude();

        // 3) Experimento para justificar o LIMITE
        experimentoLimite();
    }

    private static void testarCorretude() {
        Random rnd = new Random(42);
        int[][] bordas = {
            {}, {7}, {2, 1}, {1, 2, 3, 4, 5, 6, 7, 8}, {8, 7, 6, 5, 4, 3, 2, 1},
            {5, 5, 5, 5, 5}, {3, -1, 0, -7, 3, 10, -1},
        };
        int total = 0, ok = 0;
        for (int[] c : bordas) {
            total++;
            if (confere(c)) ok++;
        }
        // tamanhos dos dois lados do limite (para exercitar as duas partes)
        for (int t = 0; t < 1000; t++) {
            int n = rnd.nextInt(300);
            int[] v = new int[n];
            for (int i = 0; i < n; i++) v[i] = rnd.nextInt(201) - 100; // muitos repetidos
            total++;
            if (confere(v)) ok++;
        }
        System.out.printf("Corretude: %d/%d testes corretos%n", ok, total);
        if (ok != total) throw new AssertionError("algoritmo híbrido incorreto");
    }

    private static boolean confere(int[] original) {
        int[] esperado = original.clone();
        Arrays.sort(esperado);
        int[] obtido = original.clone();
        ordena(obtido);
        return Arrays.equals(esperado, obtido);
    }

    private static void experimentoLimite() {
        final int n = 1_000_000, reps = 7;
        int[] limites = {0, 4, 8, 12, 16, 20, 24, 32, 48, 64, 128};
        Random rnd = new Random(2026);
        int[] base = new int[n];
        for (int i = 0; i < n; i++) base[i] = rnd.nextInt();

        // aquecimento da JVM (compilação JIT), para não distorcer a 1ª medida
        for (int k = 0; k < 3; k++) {
            int[] v = base.clone();
            quickSortHibrido(v, 0, n - 1, LIMITE);
        }

        System.out.printf("%nTempo médio de %d execuções, n = %d (aleatório):%n", reps, n);
        System.out.println("LIMITE | tempo (ms)");
        for (int lim : limites) {
            long soma = 0;
            for (int k = 0; k < reps; k++) {
                int[] v = base.clone();
                long ini = System.nanoTime();
                quickSortHibrido(v, 0, n - 1, lim);
                soma += System.nanoTime() - ini;
            }
            System.out.printf("%6d | %8.2f%s%n", lim, soma / reps / 1e6,
                    lim == 0 ? "   (QuickSort puro)" : lim == LIMITE ? "   <- adotado" : "");
        }
    }
}
