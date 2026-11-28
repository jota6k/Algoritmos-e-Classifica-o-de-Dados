package expressoes;

import java.util.ArrayList;

public class Multiplication extends Expression {
    private ArrayList<Expression> fatores = new ArrayList<>();

    public Multiplication(Expression... itens) {
        for (Expression e : itens) {
            fatores.add(e);
        }
    }

    public void add(Expression e) {
        fatores.add(e);
    }

    @Override
    public double evaluate() {
        double total = 1;
        for (Expression e : fatores) {
            total *= e.evaluate();
        }
        return total;
    }
}
