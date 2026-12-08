#!/usr/bin/env bash
# Compila e executa todas as implementações do repositório (exceto TP2/TP3).
# Uso: ./testar-tudo.sh        (requer JDK 11+; não altera nenhum arquivo do repositório)
set -e
RAIZ="$(cd "$(dirname "$0")" && pwd)"
TMP="$(mktemp -d)"
trap 'rm -rf "$TMP"' EXIT
JAVAC="javac -encoding UTF-8 -nowarn"
JAVA="java -Dstdout.encoding=UTF-8"
ok() { echo; echo "========== $1 =========="; }

ok "Herança com veículos"
mkdir -p "$TMP/heranca"
cp "$RAIZ/Exercícios entregáveis/Exercício - Herança com veículos/"*.java "$TMP/heranca/"
# o Main foi entregue sem a extensão .java; copiamos com a extensão só para compilar
cp "$RAIZ/Exercícios entregáveis/Exercício - Herança com veículos/Main" "$TMP/heranca/Main.java"
$JAVAC -d "$TMP/heranca/out" "$TMP/heranca/"*.java
$JAVA -cp "$TMP/heranca/out" Main

ok "Supermercado (entrada simulada: um pedido de 2 FEIJAO pago com PIX)"
$JAVAC -d "$TMP/super" "$RAIZ/Exercícios entregáveis/Exercício - Supermercado/"*.java
printf '1\nCliente Teste\n000.000.000-00\n1\n2\nn\n2\n4\n0\n' | $JAVA -cp "$TMP/super" Main

ok "Expressões aritméticas compostas"
$JAVAC -d "$TMP/expr" "$RAIZ/Exercícios entregáveis/Exercício sobre expressões aritméticas compostas/"*.java
$JAVA -cp "$TMP/expr" expressoes.Main

ok "Prática de ordenação (ShakeSort, HeapSort iterativo, QuickSort mediana de 3, BucketSort)"
$JAVAC -d "$TMP/ord" "$RAIZ/Exercícios entregáveis/Prática de Programação Java com algoritmos de ordenação/"*.java
for c in ShakeSort HeapSortIterativo QuickSortMediana3 BucketSortInteiros; do $JAVA -Xss64m -cp "$TMP/ord" $c; done

ok "Algoritmo de ordenação híbrido"
$JAVAC -d "$TMP/hib" "$RAIZ/Exercícios entregáveis/Algoritmo de Ordenação Híbrido/"*.java
$JAVA -cp "$TMP/hib" QuickSortHibrido

ok "Estruturas de dados"
$JAVAC -d "$TMP/ed" "$RAIZ/Implementações das aulas/Estruturas de Dados/"*.java
$JAVA -cp "$TMP/ed" Main

ok "Grafos"
$JAVAC -d "$TMP/grafos" "$RAIZ/Implementações das aulas/Grafos/"*.java
$JAVA -cp "$TMP/grafos" Main

ok "Trabalho Prático 1 - testes de corretude"
$JAVAC -d "$TMP/tp1" "$RAIZ/Trabalho Prático 1/src/tp1/"*.java
$JAVA -Xss512m -cp "$TMP/tp1" tp1.TesteCorretude | tail -n 15

echo; echo "TUDO COMPILOU E EXECUTOU SEM ERROS."
