package hw3;

interface DiscountStrategy {
    double apply(double price);
}

class NoDiscount implements DiscountStrategy {
    public double apply(double price) { return price; }
}

class PercentDiscount implements DiscountStrategy {
    private double percent;
    PercentDiscount(double percent) { this.percent = percent; }
    public double apply(double price) { return price - price * percent / 100; }
}

class FixedDiscount implements DiscountStrategy {
    private double amount;
    FixedDiscount(double amount) { this.amount = amount; }
    public double apply(double price) { return Math.max(0, price - amount); }
}

class Order {
    private double price;
    private DiscountStrategy strategy;

    Order(double price, DiscountStrategy strategy) {
        this.price = price;
        this.strategy = strategy;
    }

    double getFinalPrice() {
        return strategy.apply(price);
    }
}

public class Strategy {
    public static void main(String[] args) {
        System.out.println(new Order(1000, new NoDiscount()).getFinalPrice());       // 1000.0
        System.out.println(new Order(1000, new PercentDiscount(10)).getFinalPrice()); // 900.0
        System.out.println(new Order(1000, new FixedDiscount(150)).getFinalPrice());  // 850.0
    }
}