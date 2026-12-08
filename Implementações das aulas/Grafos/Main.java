import java.util.List;
import java.util.Random;

/**
 * Executa todos os algoritmos de grafos sobre os exemplos do livro do
 * Cormen et al. e confere os resultados com os valores do livro. No final,
 * compara Dijkstra, Bellman-Ford e Floyd-Warshall entre si em grafos
 * aleatórios (os três precisam dar as mesmas distâncias).
 *
 * Autor: João Vitor Munhoz Teixeira
 */
public class Main {

    private static int verificacoes = 0;

    public static void main(String[] args) {
        bfs();
        dfsTopologica();
        arvoreGeradoraMinima();
        dijkstra();
        bellmanFord();
        floydWarshall();
        fluxoMaximo();
        comparacaoAleatoria();
        System.out.printf("%nTodas as %d verificações passaram.%n", verificacoes);
    }

    static void bfs() {
        titulo("Busca em largura (Cormen, fig. 22.3)");
        Grafo g = new Grafo(false, "r", "s", "t", "u", "v", "w", "x", "y");
        String[][] e = {{"r","s"},{"r","v"},{"s","w"},{"w","t"},{"w","x"},
                        {"t","x"},{"t","u"},{"x","u"},{"x","y"},{"u","y"}};
        for (String[] a : e) g.adicionaAresta(a[0], a[1]);
        int s = g.vertice("s");
        BuscaEmLargura b = new BuscaEmLargura(g, s);
        for (int v = 0; v < g.numVertices(); v++)
            System.out.printf("dist(s, %s) = %d   caminho: %s%n", g.rotulo(v), b.dist[v], g.caminho(b.pai, s, v));
        int[] esperado = {1, 0, 2, 3, 2, 1, 2, 3};
        for (int v = 0; v < esperado.length; v++) confere(b.dist[v] == esperado[v], "BFS dist " + g.rotulo(v));
    }

    static void dfsTopologica() {
        titulo("Busca em profundidade + ordenação topológica (Cormen, fig. 22.7)");
        Grafo g = new Grafo(true, "cueca", "calça", "cinto", "camisa", "gravata",
                                  "paletó", "meias", "sapatos", "relógio");
        String[][] e = {{"cueca","calça"},{"cueca","sapatos"},{"calça","cinto"},{"calça","sapatos"},
                        {"cinto","paletó"},{"camisa","cinto"},{"camisa","gravata"},
                        {"gravata","paletó"},{"meias","sapatos"}};
        for (String[] a : e) g.adicionaAresta(a[0], a[1]);
        BuscaEmProfundidade dfs = new BuscaEmProfundidade(g);
        List<Integer> ordem = dfs.ordemTopologica();
        StringBuilder sb = new StringBuilder();
        for (int v : ordem) sb.append(g.rotulo(v)).append(" ");
        System.out.println("ordem para se vestir: " + sb);
        // cada aresta (u, v) precisa ter u antes de v
        for (Aresta a : g.arestas())
            confere(ordem.indexOf(a.origem) < ordem.indexOf(a.destino), "topológica " + a);
        for (int v = 0; v < g.numVertices(); v++)
            confere(dfs.d[v] < dfs.f[v], "d < f");

        g.adicionaAresta("paletó", "cueca");   // cria um ciclo
        confere(new BuscaEmProfundidade(g).temCiclo(), "detecção de ciclo");
        System.out.println("com a aresta paletó -> cueca o grafo passa a ter ciclo: detectado");
    }

    static void arvoreGeradoraMinima() {
        titulo("Árvore geradora mínima (Cormen, fig. 23.1)");
        Grafo g = new Grafo(false, "a", "b", "c", "d", "e", "f", "g", "h", "i");
        Object[][] e = {{"a","b",4},{"a","h",8},{"b","c",8},{"b","h",11},{"c","d",7},
                        {"c","f",4},{"c","i",2},{"d","e",9},{"d","f",14},{"e","f",10},
                        {"f","g",2},{"g","h",1},{"g","i",6},{"h","i",7}};
        for (Object[] a : e) g.adicionaAresta((String) a[0], (String) a[1], (Integer) a[2]);
        Kruskal k = new Kruskal(g);
        Prim p = new Prim(g, g.vertice("a"));
        StringBuilder sb = new StringBuilder();
        for (Aresta a : k.arvore) sb.append(g.rotulo(a.origem)).append("-").append(g.rotulo(a.destino))
                                    .append("(").append(Aresta.fmt(a.peso)).append(") ");
        System.out.println("Kruskal: " + sb + "  peso = " + Aresta.fmt(k.pesoTotal));
        System.out.println("Prim   : " + String.join(" ", p.arestas(g)) + "  peso = " + Aresta.fmt(p.pesoTotal));
        confere(k.pesoTotal == 37 && p.pesoTotal == 37, "AGM com peso 37");
        confere(k.arvore.size() == g.numVertices() - 1, "AGM com V-1 arestas");
    }

    static Grafo grafoDijkstra() {   // Cormen, fig. 24.6
        Grafo g = new Grafo(true, "s", "t", "x", "y", "z");
        Object[][] e = {{"s","t",10},{"s","y",5},{"t","x",1},{"t","y",2},{"y","t",3},
                        {"y","x",9},{"y","z",2},{"x","z",4},{"z","s",7},{"z","x",6}};
        for (Object[] a : e) g.adicionaAresta((String) a[0], (String) a[1], (Integer) a[2]);
        return g;
    }

    static void dijkstra() {
        titulo("Dijkstra (Cormen, fig. 24.6)");
        Grafo g = grafoDijkstra();
        Dijkstra d = new Dijkstra(g, 0);
        imprimeDistancias(g, d.dist, d.pai);
        double[] esperado = {0, 8, 9, 5, 7};
        for (int v = 0; v < esperado.length; v++) confere(d.dist[v] == esperado[v], "Dijkstra " + g.rotulo(v));
    }

    static void bellmanFord() {
        titulo("Bellman-Ford com pesos negativos (Cormen, fig. 24.4)");
        Grafo g = new Grafo(true, "s", "t", "x", "y", "z");
        Object[][] e = {{"s","t",6},{"s","y",7},{"t","x",5},{"t","y",8},{"t","z",-4},
                        {"x","t",-2},{"y","x",-3},{"y","z",9},{"z","s",2},{"z","x",7}};
        for (Object[] a : e) g.adicionaAresta((String) a[0], (String) a[1], (Integer) a[2]);
        BellmanFord bf = new BellmanFord(g, 0);
        imprimeDistancias(g, bf.dist, bf.pai);
        double[] esperado = {0, 2, 4, 7, -2};
        confere(bf.semCicloNegativo, "sem ciclo negativo");
        for (int v = 0; v < esperado.length; v++) confere(bf.dist[v] == esperado[v], "BF " + g.rotulo(v));

        g.adicionaAresta("x", "s", -20);     // cria ciclo negativo s -> y -> x -> s
        confere(!new BellmanFord(g, 0).semCicloNegativo, "ciclo negativo detectado");
        System.out.println("com a aresta x -> s (-20) surge um ciclo negativo: detectado");
    }

    static void floydWarshall() {
        titulo("Floyd-Warshall (Cormen, fig. 25.4)");
        Grafo g = new Grafo(true, "1", "2", "3", "4", "5");
        Object[][] e = {{"1","2",3},{"1","3",8},{"1","5",-4},{"2","4",1},{"2","5",7},
                        {"3","2",4},{"4","1",2},{"4","3",-5},{"5","4",6}};
        for (Object[] a : e) g.adicionaAresta((String) a[0], (String) a[1], (Integer) a[2]);
        FloydWarshall fw = new FloydWarshall(g);
        System.out.print(fw.matriz());
        System.out.println("caminho 1 -> 2: " + fw.caminho(g, 0, 1));
        double[][] esperado = {{0, 1, -3, 2, -4}, {3, 0, -4, 1, -1}, {7, 4, 0, 5, 3},
                               {2, -1, -5, 0, -2}, {8, 5, 1, 6, 0}};
        for (int i = 0; i < 5; i++)
            for (int j = 0; j < 5; j++) confere(fw.dist[i][j] == esperado[i][j], "FW " + i + "," + j);
        confere(fw.caminho(g, 0, 1).equals("1 -> 5 -> 4 -> 3 -> 2"), "FW caminho");
        confere(!fw.temCicloNegativo(), "FW sem ciclo negativo");
    }

    static void fluxoMaximo() {
        titulo("Fluxo máximo - Edmonds-Karp (Cormen, fig. 26.1)");
        Grafo g = new Grafo(true, "s", "v1", "v2", "v3", "v4", "t");
        Object[][] e = {{"s","v1",16},{"s","v2",13},{"v1","v3",12},{"v2","v1",4},{"v2","v4",14},
                        {"v3","v2",9},{"v3","t",20},{"v4","v3",7},{"v4","t",4}};
        for (Object[] a : e) g.adicionaAresta((String) a[0], (String) a[1], (Integer) a[2]);
        FluxoMaximo fm = new FluxoMaximo(g, g.vertice("s"), g.vertice("t"));
        System.out.println("fluxo máximo = " + Aresta.fmt(fm.valor));
        StringBuilder corte = new StringBuilder();
        double capCorte = 0;
        for (Aresta a : g.arestas())
            if (fm.ladoS[a.origem] && !fm.ladoS[a.destino]) {
                corte.append(g.rotulo(a.origem)).append("->").append(g.rotulo(a.destino)).append(" ");
                capCorte += a.peso;
            }
        System.out.println("corte mínimo: " + corte + " capacidade = " + Aresta.fmt(capCorte));
        confere(fm.valor == 23, "fluxo máximo 23");
        confere(capCorte == fm.valor, "fluxo máximo = corte mínimo");
        for (int v = 0; v < g.numVertices(); v++) {   // conservação de fluxo
            if (v == 0 || v == 5) continue;
            double entra = 0, sai = 0;
            for (int u = 0; u < g.numVertices(); u++) { entra += fm.fluxo[u][v]; sai += fm.fluxo[v][u]; }
            confere(entra == sai, "conservação em " + g.rotulo(v));
        }
    }

    static void comparacaoAleatoria() {
        titulo("Dijkstra x Bellman-Ford x Floyd-Warshall em 200 grafos aleatórios");
        Random rnd = new Random(7);
        for (int t = 0; t < 200; t++) {
            int n = 2 + rnd.nextInt(30);
            Grafo g = new Grafo(rnd.nextBoolean(), n);
            int m = rnd.nextInt(n * 4);
            for (int i = 0; i < m; i++) g.adicionaAresta(rnd.nextInt(n), rnd.nextInt(n), rnd.nextInt(50));
            FloydWarshall fw = new FloydWarshall(g);
            for (int s = 0; s < n; s++) {
                Dijkstra d = new Dijkstra(g, s);
                BellmanFord bf = new BellmanFord(g, s);
                for (int v = 0; v < n; v++)
                    confere(d.dist[v] == bf.dist[v] && d.dist[v] == fw.dist[s][v], "comparação");
            }
            if (!g.ehOrientado()) {
                Kruskal k = new Kruskal(g);
                // Prim só cobre a componente de 0; compara quando o grafo é conexo
                if (k.arvore.size() == n - 1) confere(k.pesoTotal == new Prim(g, 0).pesoTotal, "Kruskal = Prim");
            }
        }
        System.out.println("distâncias e pesos de AGM iguais nos três/dois algoritmos: ok");
    }

    static void imprimeDistancias(Grafo g, double[] dist, int[] pai) {
        for (int v = 0; v < g.numVertices(); v++)
            System.out.printf("dist(%s) = %3s   caminho: %s%n", g.rotulo(v), Aresta.fmt(dist[v]), g.caminho(pai, 0, v));
    }

    static void titulo(String t) { System.out.println("\n== " + t + " =="); }

    static void confere(boolean condicao, String descricao) {
        verificacoes++;
        if (!condicao) throw new AssertionError("FALHOU: " + descricao);
    }
}
