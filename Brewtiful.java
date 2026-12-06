public class Brewtiful {
    private static final String PESO = "₱";

    private static void printOrder(Coffee coffee) {
        System.out.println("Order: " + coffee.getDescription());
        System.out.println("Cost: " + PESO + String.format("%.2f", coffee.getCost()));
        System.out.println("----------------------");
    }

    public static void main(String[] args) {
        // Basic coffee
        Coffee order1 = new BlackCoffee();
        printOrder(order1);

        // Black Coffee with Milk
        Coffee order2 = new Milk(new BlackCoffee());
        printOrder(order2);

        // Black Coffee with Caramel Syrup
        Coffee order3 = new CaramelSyrup(new BlackCoffee());
        printOrder(order3);

        // Black Coffee with Milk and Caramel Syrup
        Coffee order4 = new CaramelSyrup(new Milk(new BlackCoffee()));
        printOrder(order4);

        // Black Coffee with double Milk and Caramel Syrup
        Coffee order5 = new CaramelSyrup(new Milk(new Milk(new BlackCoffee())));
        printOrder(order5);
    }
}
