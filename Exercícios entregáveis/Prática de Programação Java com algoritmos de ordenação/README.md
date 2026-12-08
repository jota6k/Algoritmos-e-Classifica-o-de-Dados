# Prática de Programação Java com algoritmos de ordenação (aula de 06/10/2026)

Feito em dupla por **João Munhoz** e **Tiago Saraçol**.

| Arquivo | Exercício |
|---|---|
| `ShakeSort.java` | [1] Bubblesort bidirecional ("coqueteleira"), encolhendo os limites até a última troca |
| `HeapSortIterativo.java` | [2] HeapSort com MAXIMIZA-HEAP iterativo (recursão de cauda trocada por laço) |
| `QuickSortMediana3.java` | [3] QuickSort com pivô pela mediana de três (`A[p]`, `A[meio]`, `A[r]`) |
| `BucketSortInteiros.java` | [4] Bucket Sort para inteiros quaisquer, com inserção em listas encadeadas |
| `Testes.java` | compara cada algoritmo com `Arrays.sort` em casos de borda, 500 vetores aleatórios e um vetor de 20.000 elementos |

## Como executar

```powershell
javac *.java
java ShakeSort
java HeapSortIterativo
java QuickSortMediana3
java BucketSortInteiros
```

Cada classe imprime um exemplo (antes/depois) e o resultado dos testes, por exemplo
`QuickSort mediana de 3: 508/508 testes corretos`.
