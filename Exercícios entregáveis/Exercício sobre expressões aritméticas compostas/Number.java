package expressoes;

public class Number extends Expression {
    private double valor;

    public Number(double valor) {
        this.valor = valor;
    }

    @Override
    public double evaluate() {
        return valor;
    }
}
