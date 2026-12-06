public abstract class CoffeeDecorator implements Coffee {
    private Coffee wrappedCoffee;

    public CoffeeDecorator(Coffee wrappedCoffee) {
        this.wrappedCoffee = wrappedCoffee;
    }

    public void setWrappedCoffee(Coffee wrappedCoffee) {
        this.wrappedCoffee = wrappedCoffee;
    }

    protected Coffee getWrappedCoffee() {
        return wrappedCoffee;
    }

    @Override
    public String getDescription() {
        return wrappedCoffee.getDescription();
    }

    @Override
    public double getCost() {
        return wrappedCoffee.getCost();
    }
}
