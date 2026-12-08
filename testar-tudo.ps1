# Compila e executa todas as implementações do repositório (exceto TP2/TP3).
# Uso (PowerShell, na raiz do repositório):  .\testar-tudo.ps1
# Requer JDK 11+. Não altera nenhum arquivo do repositório.
$ErrorActionPreference = 'Stop'
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8
$raiz = $PSScriptRoot
$tmp  = Join-Path ([System.IO.Path]::GetTempPath()) ("acd-" + [guid]::NewGuid())
New-Item -ItemType Directory $tmp | Out-Null

function Compila([string]$destino, [string[]]$fontes) {
    & javac -encoding UTF-8 -nowarn -d $destino @fontes
    if ($LASTEXITCODE -ne 0) { throw "erro de compilação em $destino" }
}
function Executa([string[]]$argumentos) {
    & java "-Dstdout.encoding=UTF-8" @argumentos
    if ($LASTEXITCODE -ne 0) { throw "erro na execução: $argumentos" }
}
function Titulo([string]$t) { Write-Host "`n========== $t ==========" }
function Fontes([string]$pasta) { (Get-ChildItem (Join-Path $raiz $pasta) -Filter *.java).FullName }

try {
    Titulo 'Herança com veículos'
    $h = Join-Path $tmp 'heranca'; New-Item -ItemType Directory $h | Out-Null
    $pastaH = Join-Path $raiz 'Exercícios entregáveis\Exercício - Herança com veículos'
    Copy-Item (Join-Path $pastaH '*.java') $h
    # o Main foi entregue sem a extensão .java; copiamos com a extensão só para compilar
    Copy-Item (Join-Path $pastaH 'Main') (Join-Path $h 'Main.java')
    Compila "$h\out" (Get-ChildItem $h -Filter *.java).FullName
    Executa @('-cp', "$h\out", 'Main')

    Titulo 'Supermercado (entrada simulada: um pedido de 2 FEIJAO pago com PIX)'
    Compila "$tmp\super" (Fontes 'Exercícios entregáveis\Exercício - Supermercado')
    "1`nCliente Teste`n000.000.000-00`n1`n2`nn`n2`n4`n0`n" | & java -cp "$tmp\super" Main

    Titulo 'Expressões aritméticas compostas'
    Compila "$tmp\expr" (Fontes 'Exercícios entregáveis\Exercício sobre expressões aritméticas compostas')
    Executa @('-cp', "$tmp\expr", 'expressoes.Main')

    Titulo 'Prática de ordenação'
    Compila "$tmp\ord" (Fontes 'Exercícios entregáveis\Prática de Programação Java com algoritmos de ordenação')
    foreach ($c in 'ShakeSort', 'HeapSortIterativo', 'QuickSortMediana3', 'BucketSortInteiros') {
        Executa @('-Xss64m', '-cp', "$tmp\ord", $c)
    }

    Titulo 'Algoritmo de ordenação híbrido'
    Compila "$tmp\hib" (Fontes 'Exercícios entregáveis\Algoritmo de Ordenação Híbrido')
    Executa @('-cp', "$tmp\hib", 'QuickSortHibrido')

    Titulo 'Estruturas de dados'
    Compila "$tmp\ed" (Fontes 'Implementações das aulas\Estruturas de Dados')
    Executa @('-cp', "$tmp\ed", 'Main')

    Titulo 'Grafos'
    Compila "$tmp\grafos" (Fontes 'Implementações das aulas\Grafos')
    Executa @('-cp', "$tmp\grafos", 'Main')

    Titulo 'Trabalho Prático 1 - testes de corretude'
    Compila "$tmp\tp1" (Fontes 'Trabalho Prático 1\src\tp1')
    & java -Xss512m -cp "$tmp\tp1" tp1.TesteCorretude | Select-Object -Last 15

    Write-Host "`nTUDO COMPILOU E EXECUTOU SEM ERROS."
}
finally {
    Remove-Item -Recurse -Force $tmp
}
