package expressoes;

import java.util.ArrayList;

public class Subtraction extends Expression {
    private ArrayList<Expression> parcelas = new ArrayList<>();

    public Subtraction(Expression... itens) {
        for (Expression e : itens) {
            parcelas.add(e);
        }
    }

    public void add(Expression e) {
        parcelas.add(e);
    }

    @Override
    public double evaluate() {
        double total = parcelas.get(0).evaluate();
        for (int i = 1; i < parcelas.size(); i++) {
            total -= parcelas.get(i).evaluate();
        }
        return total;
    }
}
