import java.util.List;
import java.util.Random;
import java.util.TreeSet;

/**
 * Demonstra e testa as estruturas de dados: ListaLigada, PilhaLigada, Fila e
 * ArvoreBinariaBusca. Cada "confere" interrompe o programa se algo der errado.
 *
 * Autor: João Vitor Munhoz Teixeira
 */
public class Main {

    private static int testes = 0;

    public static void main(String[] args) {
        System.out.println("== Lista ligada ==");
        ListaLigada<String> lista = new ListaLigada<>();
        lista.insereNoFim("B");
        lista.insereNoFim("C");
        lista.insereNoInicio("A");
        lista.insereNoFim("D");
        System.out.println(lista);
        confere(lista.toString().equals("[A -> B -> C -> D]"), "inserções");
        confere(lista.get(2).equals("C"), "get");
        confere(lista.remove("C") && !lista.contem("C"), "remove do meio");
        confere(lista.removeDoFim().equals("D") && lista.ultimo().equals("B"), "removeDoFim");
        confere(lista.removeDoInicio().equals("A") && lista.tamanho() == 1, "removeDoInicio");
        lista.removeDoInicio();
        confere(lancaExcecao(lista::removeDoInicio), "exceção em lista vazia");
        System.out.println("lista vazia lança ListaVaziaException: ok");

        System.out.println("\n== Pilha (LIFO) ==");
        Pilha<Integer> pilha = new PilhaLigada<>();
        for (int i = 1; i <= 5; i++) pilha.empilha(i);
        System.out.println(pilha);
        StringBuilder sb = new StringBuilder();
        while (!pilha.estaVazia()) sb.append(pilha.desempilha());
        System.out.println("desempilhando: " + sb);
        confere(sb.toString().equals("54321"), "ordem LIFO");
        confere(balanceado("{[()()]}") && !balanceado("([)]") && !balanceado("(("),
                "aplicação: parênteses balanceados");
        System.out.println("parênteses balanceados \"{[()()]}\": " + balanceado("{[()()]}")
                + ", \"([)]\": " + balanceado("([)]"));

        System.out.println("\n== Fila (FIFO) ==");
        Fila<String> fila = new Fila<>();
        fila.enfileira("Ana");
        fila.enfileira("Bruno");
        fila.enfileira("Carla");
        System.out.println(fila);
        confere(fila.desenfileira().equals("Ana") && fila.frente().equals("Bruno"), "ordem FIFO");

        System.out.println("\n== Árvore binária de busca ==");
        ArvoreBinariaBusca<Integer> abb = new ArvoreBinariaBusca<>();
        for (int x : new int[]{15, 6, 18, 3, 7, 17, 20, 2, 4, 13, 9}) abb.insere(x); // Cormen fig. 12.2
        System.out.println("em ordem : " + abb.emOrdem());
        System.out.println("pré-ordem: " + abb.preOrdem());
        System.out.println("altura = " + abb.altura() + ", mínimo = " + abb.minimo()
                + ", máximo = " + abb.maximo());
        confere(abb.altura() == 4 && abb.minimo() == 2 && abb.maximo() == 20, "altura/min/max");
        abb.remove(6);   // nó com dois filhos
        abb.remove(13);  // nó com um filho
        abb.remove(2);   // folha
        System.out.println("após remover 6, 13 e 2: " + abb.emOrdem());
        confere(abb.emOrdem().equals(List.of(3, 4, 7, 9, 15, 17, 18, 20)), "remoções");

        // teste aleatório comparando com java.util.TreeSet
        Random rnd = new Random(1);
        ArvoreBinariaBusca<Integer> a = new ArvoreBinariaBusca<>();
        TreeSet<Integer> ref = new TreeSet<>();
        for (int i = 0; i < 20_000; i++) {
            int v = rnd.nextInt(2000);
            if (rnd.nextBoolean()) confere(a.insere(v) == ref.add(v), "insere aleatório");
            else                   confere(a.remove(v) == ref.remove(v), "remove aleatório");
        }
        confere(a.emOrdem().equals(List.copyOf(ref)) && a.tamanho() == ref.size(),
                "ABB x TreeSet");
        System.out.println("20.000 operações aleatórias conferidas com TreeSet: ok");

        System.out.printf("%nTodas as %d verificações passaram.%n", testes);
    }

    /** Exemplo de uso da pilha: verifica se (), [] e {} estão balanceados. */
    static boolean balanceado(String s) {
        Pilha<Character> p = new PilhaLigada<>();
        for (char c : s.toCharArray()) {
            if ("([{".indexOf(c) >= 0) {
                p.empilha(c);
            } else if (")]}".indexOf(c) >= 0) {
                if (p.estaVazia()) return false;
                char abre = p.desempilha();
                if ("([{".indexOf(abre) != ")]}".indexOf(c)) return false;
            }
        }
        return p.estaVazia();
    }

    private static boolean lancaExcecao(Runnable r) {
        try {
            r.run();
            return false;
        } catch (ListaVaziaException e) {
            return true;
        }
    }

    private static void confere(boolean condicao, String descricao) {
        testes++;
        if (!condicao) throw new AssertionError("FALHOU: " + descricao);
    }
}
