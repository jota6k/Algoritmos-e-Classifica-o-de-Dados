/*
 * Autores: João Munhoz
 *          Tiago Saraçol
 */

import java.util.Arrays;
import java.util.Random;
import java.util.function.Consumer;

public class Testes {

    /** Compara o resultado do algoritmo com Arrays.sort em vários casos. */
    public static void executar(String nome, Consumer<int[]> ordenador) {
        Random rnd = new Random(42);
        int falhas = 0, total = 0;

        // Casos de borda
        int[][] bordas = {
            {},                          // vazio
            {7},                         // um elemento
            {2, 1},                      // dois elementos
            {1, 2, 3, 4, 5, 6, 7, 8},    // já ordenado
            {8, 7, 6, 5, 4, 3, 2, 1},    // ordem inversa
            {5, 5, 5, 5, 5},             // todos iguais
            {3, -1, 0, -7, 3, 10, -1},   // negativos e repetidos
        };
        for (int[] c : bordas) {
            total++;
            if (!confere(ordenador, c)) {
                falhas++;
                System.out.println("  FALHOU em " + Arrays.toString(c));
            }
        }

        // Vetores aleatórios de vários tamanhos
        for (int t = 0; t < 500; t++) {
            int n = rnd.nextInt(200);
            int[] v = new int[n];
            for (int i = 0; i < n; i++) v[i] = rnd.nextInt(2001) - 1000;
            total++;
            if (!confere(ordenador, v)) falhas++;
        }

        // Um vetor grande, também cronometrado
        int[] grande = new int[20_000];
        for (int i = 0; i < grande.length; i++) grande[i] = rnd.nextInt(1_000_000);
        long ini = System.nanoTime();
        boolean ok = confere(ordenador, grande);
        long ms = (System.nanoTime() - ini) / 1_000_000;
        total++;
        if (!ok) falhas++;

        System.out.printf("%s: %d/%d testes corretos (n=20000 em %d ms)%n",
                nome, total - falhas, total, ms);
    }

    private static boolean confere(Consumer<int[]> ordenador, int[] original) {
        int[] esperado = original.clone();
        Arrays.sort(esperado);
        int[] obtido = original.clone();
        ordenador.accept(obtido);
        return Arrays.equals(esperado, obtido);
    }
}
