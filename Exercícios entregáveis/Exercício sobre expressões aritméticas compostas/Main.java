package expressoes;

public class Main {
    public static void main(String[] args) {
        Expression e1 = new Multiplication(
                new Sum(new Number(10), new Number(20)),
                new Subtraction(new Number(50), new Number(5))
        );
        System.out.println("(10 + 20) x (50 - 5) = " + e1.evaluate());

        Expression e2 = new Sum(new Number(10), new Number(20), new Number(30));
        System.out.println("10 + 20 + 30 = " + e2.evaluate());

        Expression e3 = new Multiplication(
                new Sum(new Number(10), new Number(20)),
                new Number(5)
        );
        System.out.println("(10 + 20) x 5 = " + e3.evaluate());

        Expression e4 = new Division(
                new Subtraction(new Number(100), new Number(20)),
                new Sum(new Number(5), new Number(3))
        );
        System.out.println("(100 - 20) / (5 + 3) = " + e4.evaluate());

        Expression e5 = new Subtraction(
                new Multiplication(
                        new Sum(new Number(10), new Number(20)),
                        new Number(5)
                ),
                new Sum(
                        new Division(new Number(100), new Number(4)),
                        new Number(7)
                )
        );
        System.out.println("((10 + 20) x 5) - ((100 / 4) + 7) = " + e5.evaluate());
    }
}
