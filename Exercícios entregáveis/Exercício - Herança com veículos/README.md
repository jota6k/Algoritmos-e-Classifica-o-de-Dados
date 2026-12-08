# Exercício: Herança com veículos

`Vehicle` é a superclasse (passageiros, capacidade do tanque, consumo); `Truck` acrescenta a
capacidade de carga e `OffRoad` a altura do solo. As subclasses reaproveitam o construtor da
superclasse com `super(...)` e sobrescrevem `toString()` chamando `super.toString()`.

## Como executar

O arquivo da classe principal foi entregue com o nome `Main` (sem a extensão `.java`) e
foi mantido assim para ficar igual ao envio. Para compilar, copie-o com a extensão:

```powershell
Copy-Item Main Main.java; javac *.java; java Main
```

No Linux/macOS: `cp Main Main.java && javac *.java && java Main`

Saída esperada:

```
passengers: 5, fuelCap: 50.0, mpg: 30.0
passengers: 3, fuelCap: 100.0, mpg: 15.0, cargoCap: 5000.0
passengers: 5, fuelCap: 60.0, mpg: 20.0, groundClearance: 30.0
Nova capacidade do Truck: 6000.0
```
