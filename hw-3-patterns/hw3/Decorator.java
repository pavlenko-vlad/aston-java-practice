package hw3;

interface Coffee {
    double cost();
}

class SimpleCoffee implements Coffee {
    public double cost() { return 100; }
}

abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;
    CoffeeDecorator(Coffee coffee) { this.coffee = coffee; }
}

class Milk extends CoffeeDecorator {
    Milk(Coffee coffee) { super(coffee); }
    public double cost() { return coffee.cost() + 30; }
}

class Sugar extends CoffeeDecorator {
    Sugar(Coffee coffee) { super(coffee); }
    public double cost() { return coffee.cost() + 10; }
}

class Chocolate extends CoffeeDecorator {
    Chocolate(Coffee coffee) { super(coffee); }
    public double cost() { return coffee.cost() + 50; }
}

public class Decorator {
    public static void main(String[] args) {
        Coffee coffee = new Chocolate(new Milk(new Sugar(new SimpleCoffee())));
        System.out.println("Стоимость: " + coffee.cost()); 
    }
}
