# Exercício sobre expressões aritméticas compostas

Modelo de expressões aritméticas com o padrão de projeto **Composite**:

- `Expression` é uma classe abstrata com o método `evaluate()`;
- `Number` é a folha (um valor);
- `Sum`, `Subtraction`, `Multiplication` e `Division` guardam uma lista de subexpressões
  (aceitam quantos operandos forem passados, por exemplo `new Sum(a, b, c)`).

Assim, `(10 + 20) x (50 - 5)` vira
`new Multiplication(new Sum(new Number(10), new Number(20)), new Subtraction(new Number(50), new Number(5)))`
e `evaluate()` percorre a árvore recursivamente (polimorfismo).

## Como executar

As classes estão no pacote `expressoes`:

```powershell
javac -d out *.java; java -cp out expressoes.Main
```

Saída esperada:

```
(10 + 20) x (50 - 5) = 1350.0
10 + 20 + 30 = 60.0
(10 + 20) x 5 = 150.0
(100 - 20) / (5 + 3) = 10.0
((10 + 20) x 5) - ((100 / 4) + 7) = 118.0
```
