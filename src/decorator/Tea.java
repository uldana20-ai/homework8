package decorator;

public class Tea extends Beverage {
    public Tea() {
        description = "Tea";
    }

    @Override
    public double cost() {
        return 500;
    }
}
