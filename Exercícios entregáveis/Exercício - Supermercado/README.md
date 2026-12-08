# Exercício: Supermercado

Aplicação de console que cria pedidos de um cliente, controla o estoque dos produtos e
registra a forma de pagamento.

- `Cliente` (nome, CPF), `Produto` (descrição, preço, estoque), `Item` (produto + quantidade),
  `Pedido` (cliente, itens e pagamento: um pedido **tem** vários itens, composição).
- `Descricao` e `TipoPagamento` são enumerações (`enum`).
- `Main` mostra o menu: 1) novo pedido, 2) realizar pagamento, 0) sair.

## Como executar

```powershell
javac *.java; java Main
```

> O arquivo `Main` (sem extensão e vazio) faz parte do envio original e foi mantido para o
> conteúdo ficar idêntico ao entregue. A classe principal é `Main.java`.
