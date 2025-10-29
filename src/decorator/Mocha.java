package decorator;

public class Mocha extends Beverage {
    public Mocha() {
        description = "Mocha";
    }

    @Override
    public double cost() {
        return 1100;
    }
}
