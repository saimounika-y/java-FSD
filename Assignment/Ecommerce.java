import java.util.*;

// Interface
interface Payment {
    void pay(double amount);
}

// Abstract Class
abstract class Product {
    private String name;
    private double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    abstract void display();
}

// Inheritance & Method Overriding
class Laptop extends Product {
    Laptop(String name, double price) {
        super(name, price);
    }

    @Override
    void display() {
        System.out.println(getName() + " - ₹" + getPrice());
    }
}

// Interface Implementation (Polymorphism)
class UPI implements Payment {
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using UPI");
    }
}

public class Ecommerce {
    public static void main(String[] args) {

        // Collection
        ArrayList<Product> cart = new ArrayList<>();

        cart.add(new Laptop("Laptop", 50000));

        for (Product p : cart)
            p.display();

        Payment payment = new UPI();
        payment.pay(cart.get(0).getPrice());
    }
}