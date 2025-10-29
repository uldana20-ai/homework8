package decorator;

public class CafeTest {
    public static void main(String[] args) {
        Beverage order1 = new Espresso();
        order1 = new Milk(order1);
        order1 = new Sugar(order1);
        System.out.println(order1.getDescription() + " -> " + order1.cost() + " тг");

        Beverage order2 = new Latte();
        order2 = new Caramel(order2);
        order2 = new WhippedCream(order2);
        System.out.println(order2.getDescription() + " -> " + order2.cost() + " тг");

        Beverage order3 = new Tea();
        order3 = new Milk(order3);
        order3 = new Sugar(order3);
        order3 = new Sugar(order3);
        System.out.println(order3.getDescription() + " -> " + order3.cost() + " тг");
    }
}
