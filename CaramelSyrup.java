public class CaramelSyrup extends CoffeeDecorator {
    public CaramelSyrup(Coffee wrappedCoffee) {
        super(wrappedCoffee);
    }

    @Override
    public String getDescription() {
        return getWrappedCoffee().getDescription() + ", Caramel Syrup";
    }

    @Override
    public double getCost() {
        return getWrappedCoffee().getCost() + 40.00;
    }
}
