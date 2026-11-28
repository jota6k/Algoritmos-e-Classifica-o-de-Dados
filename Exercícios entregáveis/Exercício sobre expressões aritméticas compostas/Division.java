package expressoes;

import java.util.ArrayList;

public class Division extends Expression {
    private ArrayList<Expression> fatores = new ArrayList<>();

    public Division(Expression... itens) {
        for (Expression e : itens) {
            fatores.add(e);
        }
    }

    public void add(Expression e) {
        fatores.add(e);
    }

    @Override
    public double evaluate() {
        double total = fatores.get(0).evaluate();
        for (int i = 1; i < fatores.size(); i++) {
            total /= fatores.get(i).evaluate();
        }
        return total;
    }
}
