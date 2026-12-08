# Algoritmo de Ordenação Híbrido (aula de 08/10/2026)

QuickSort (com o PARTICIONA da aula, pivô `A[r]`) que interrompe a recursão quando o
subvetor tem **16 elementos ou menos** e passa a ordená-lo com o InsertionSort. As estruturas
dos dois algoritmos originais foram mantidas: a única mudança é o teste do tamanho no início
do `quickSortHibrido`, e o `insertionSort` recebe os limites `p..r` do subvetor.

A justificativa do limite está no comentário do código: o `main` mede o tempo para
limites de 0 (QuickSort puro) até 128 em vetores aleatórios de 1.000.000 de inteiros. Qualquer
valor entre ~12 e ~64 deixou o algoritmo cerca de 20% mais rápido que o QuickSort puro, e com
128 o tempo volta a subir.

## Como executar

```powershell
javac QuickSortHibrido.java; java QuickSortHibrido
```

O programa imprime um exemplo, o resultado de 1.007 testes de corretude (comparando com
`Arrays.sort`) e a tabela de tempos por limite.
