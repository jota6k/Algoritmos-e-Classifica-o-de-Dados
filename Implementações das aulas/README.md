# Implementações das aulas

Implementações dos algoritmos e estruturas de dados estudados em aula, seguindo o
pseudocódigo do livro de Cormen et al. (*Algoritmos: teoria e prática*; a numeração de
figuras citada nos códigos é a da 3ª edição). Cada pasta tem uma classe `Main` que executa
os exemplos do livro e **confere automaticamente** os resultados: se algo estiver errado, o
programa termina com `AssertionError`.

Os algoritmos de **ordenação** estão no [Trabalho Prático 1](../Trabalho%20Prático%201)
(Bubble, Insertion, Selection, Shell, Heap, Merge, Quick, Counting, Radix e Bucket Sort) e
nos [exercícios entregáveis](../Exercícios%20entregáveis) (ShakeSort, HeapSort iterativo,
QuickSort com mediana de 3, Bucket Sort para inteiros e o QuickSort híbrido).

## Estruturas de Dados

| Classe | Conteúdo |
|---|---|
| `ListaLigada<T>` | lista simplesmente ligada genérica, com referência ao último nó, iterável |
| `Pilha<T>` / `PilhaLigada<T>` | interface de pilha e implementação por composição sobre a lista |
| `Fila<T>` | fila sobre a lista (enfileira no fim, desenfileira do início, ambos O(1)) |
| `ArvoreBinariaBusca<T>` | busca, inserção, remoção (3 casos), mínimo, máximo, altura e percursos |
| `ListaVaziaException` | exceção lançada ao remover/consultar uma estrutura vazia |

O `Main` também usa a pilha para verificar parênteses balanceados e compara a árvore com o
`java.util.TreeSet` em 20.000 operações aleatórias.

```powershell
cd "Estruturas de Dados"; javac -d out *.java; java -cp out Main
```

## Grafos

| Classe | Algoritmo | Complexidade |
|---|---|---|
| `Grafo`, `Aresta` | listas de adjacência (orientado ou não, com pesos) + matriz de pesos | O(V + E) de memória |
| `BuscaEmLargura` | BFS: distâncias em número de arestas e árvore de predecessores | O(V + E) |
| `BuscaEmProfundidade` | DFS com tempos de descoberta/término, detecção de ciclo e ordenação topológica | O(V + E) |
| `Kruskal` + `UnionFind` | árvore geradora mínima | O(E lg E) |
| `Prim` | árvore geradora mínima com fila de prioridades | O(E lg V) |
| `BellmanFord` | caminhos mínimos de única fonte com pesos negativos e detecção de ciclo negativo | O(V·E) |
| `Dijkstra` | caminhos mínimos de única fonte com pesos não negativos | O((V + E) lg V) |
| `FloydWarshall` | caminhos mínimos entre todos os pares, com matriz de predecessores | O(V³) |
| `FluxoMaximo` | Ford-Fulkerson com BFS (Edmonds-Karp) e corte mínimo | O(V·E²) |

Exemplos usados no `Main` (todos do Cormen): BFS da fig. 22.3, ordem para se vestir da
fig. 22.7, AGM da fig. 23.1 (peso 37), Bellman-Ford da fig. 24.4, Dijkstra da fig. 24.6,
Floyd-Warshall da fig. 25.4 e fluxo máximo da fig. 26.1 (valor 23). No fim, Dijkstra,
Bellman-Ford e Floyd-Warshall são comparados entre si em 200 grafos aleatórios.

```powershell
cd Grafos; javac -d out *.java; java -cp out Main
```
