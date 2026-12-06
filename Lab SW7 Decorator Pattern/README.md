# Brewtiful Coffee Shop - Decorator Pattern

## Problem Statement

**Customizing Coffee Orders**

A popular coffee shop, "Brewtiful," wants a flexible way to calculate the cost and list the ingredients of customized coffee orders. Customers can choose a basic coffee type, and then add various toppings or flavor shots. The system must allow for any combination of additions.

### Key Requirements

- **Core Component:** A basic coffee (e.g., Espresso, Black Coffee) with a base cost.
- **Dynamic Enhancements:** Additions like Milk, Sugar, Caramel Syrup, or Whipped Cream must be applied on top of the basic coffee.
- **Combinability:** Customers should be able to combine multiple additions (e.g., an Espresso with Milk and Caramel).
- **Interface Consistency:** All components (basic coffee and additions) should share a common interface so that additions can wrap other additions or the base coffee.

### Implementation Structure (Coffee Shop)

1. **The Component Interface** - `Coffee` with `getDescription()` (returns the ingredients) and `getCost()` (returns the price).
2. **The Concrete Component** - `BlackCoffee`
   - `getDescription()`: returns "Black Coffee"
   - `getCost()`: returns ₱100.00
3. **The Decorator Abstraction** - `CoffeeDecorator` (implements `Coffee`). Holds a private `Coffee` object and has a constructor/setter to wrap it. The methods typically call the wrapped object's method *before* adding their own enhancement.
4. **The Concrete Decorators**
   - `Milk` (extends `CoffeeDecorator`)
     - `getDescription()`: returns `wrappedCoffee.getDescription() + ", Milk"`
     - `getCost()`: returns `wrappedCoffee.getCost() + ₱25.00`
   - `CaramelSyrup` (extends `CoffeeDecorator`)
     - `getDescription()`: returns `wrappedCoffee.getDescription() + ", Caramel Syrup"`
     - `getCost()`: returns `wrappedCoffee.getCost() + ₱40.00`

## UML Class Diagram

```mermaid
classDiagram
    class Coffee {
        <<interface>>
        +getDescription() String
        +getCost() double
    }
    class BlackCoffee {
        +getDescription() String
        +getCost() double
    }
    class CoffeeDecorator {
        <<abstract>>
        -wrappedCoffee Coffee
        +CoffeeDecorator(Coffee)
        +setWrappedCoffee(Coffee) void
        +getDescription() String
        +getCost() double
    }
    class Milk {
        +getDescription() String
        +getCost() double
    }
    class CaramelSyrup {
        +getDescription() String
        +getCost() double
    }
    class Brewtiful {
        +main(String[] args)$ void
    }

    Coffee <|.. BlackCoffee
    Coffee <|.. CoffeeDecorator
    CoffeeDecorator <|-- Milk
    CoffeeDecorator <|-- CaramelSyrup
    CoffeeDecorator o-- Coffee : wraps
    Brewtiful ..> Coffee : uses
```

## Files

| File | Description |
|------|-------------|
| `Coffee.java` | Component interface |
| `BlackCoffee.java` | Concrete component (₱100.00) |
| `CoffeeDecorator.java` | Abstract decorator, wraps a `Coffee` |
| `Milk.java` | Concrete decorator (+₱25.00) |
| `CaramelSyrup.java` | Concrete decorator (+₱40.00) |
| `Brewtiful.java` | Main class with sample orders |

## How to run

```
javac *.java
java Brewtiful
```

If the peso sign (₱) looks garbled in your terminal, run with `java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 Brewtiful`.

## Sample Output

```
Order: Black Coffee
Cost: ₱100.00
----------------------
Order: Black Coffee, Milk
Cost: ₱125.00
----------------------
Order: Black Coffee, Caramel Syrup
Cost: ₱140.00
----------------------
Order: Black Coffee, Milk, Caramel Syrup
Cost: ₱165.00
----------------------
Order: Black Coffee, Milk, Milk, Caramel Syrup
Cost: ₱190.00
----------------------
```
