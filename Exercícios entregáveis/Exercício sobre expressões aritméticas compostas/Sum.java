package expressoes;

import java.util.ArrayList;

public class Sum extends Expression {
    private ArrayList<Expression> parcelas = new ArrayList<>();

    public Sum(Expression... itens) {
        for (Expression e : itens) {
            parcelas.add(e);
        }
    }

    public void add(Expression e) {
        parcelas.add(e);
    }

    @Override
    public double evaluate() {
        double total = 0;
        for (Expression e : parcelas) {
            total += e.evaluate();
        }
        return total;
    }
}
