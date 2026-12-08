# Exercícios entregáveis

Os arquivos destas pastas são **exatamente os enviados nas tarefas do Moodle** (conferidos
byte a byte com os envios). Por isso eles não foram "melhorados" depois da entrega; as
observações sobre cada um estão no README da própria pasta.

| Exercício | Tarefa no Moodle | Conteúdo | Como executar |
|---|---|---|---|
| [Herança com veículos](Exercício%20-%20Herança%20com%20veículos) | Exercício: Herança com veículos | `Vehicle`, `Truck` e `OffRoad` (herança, `super`, sobrescrita de `toString`) | ver README da pasta |
| [Supermercado](Exercício%20-%20Supermercado) | Exercício: Supermercado | Cliente, Produto, Item, Pedido, enums `Descricao` e `TipoPagamento`, menu em console | `javac *.java && java Main` |
| [Expressões aritméticas compostas](Exercício%20sobre%20expressões%20aritméticas%20compostas) | Exercício sobre expressões aritméticas compostas | classe abstrata `Expression` + `Number`, `Sum`, `Subtraction`, `Multiplication`, `Division` (padrão Composite) | `javac -d out *.java && java -cp out expressoes.Main` |
| [Prática de ordenação](Prática%20de%20Programação%20Java%20com%20algoritmos%20de%20ordenação) | Prática de Programação Java com algoritmos de ordenação (06/10) | ShakeSort, HeapSort com MAXIMIZA-HEAP iterativo, QuickSort com mediana de 3, BucketSort para inteiros com listas encadeadas | `javac *.java && java ShakeSort` (idem para as outras classes) |
| [Ordenação híbrida](Algoritmo%20de%20Ordenação%20Híbrido) | Algoritmo de Ordenação Híbrido (08/10) | QuickSort + InsertionSort para subvetores com até 16 elementos, com experimento que justifica o limite | `javac QuickSortHibrido.java && java QuickSortHibrido` |

Para compilar e rodar tudo de uma vez, use o script da raiz do repositório
(`testar-tudo.ps1` no Windows ou `testar-tudo.sh` no Linux/macOS).
