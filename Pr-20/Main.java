// 20. ⭐ (Most Important Placement Question)
// Design an E-Commerce Discount System:
// Base class: Product
// Subclasses:
// Electronics (10% discount)
// Clothing (20% discount)
// Grocery (5% discount)
// Override method calculateDiscount()

class Product {
    void calculateDiscount() {
        System.out.println("Method to calculate discount...");
    }
}

class Electronics extends Product {
    double price;

    Electronics(double price) {
        this.price = price;
    }

    @Override
    void calculateDiscount() {
        System.out.println("---------- Category: Electronics Item ----------");
        double discount_amount = price * 0.10;
        double final_price = price - discount_amount;

        System.out.println("Original Price: " + price);
        System.out.println("Price after 10% Discount: " + final_price);
    }
}

class Clothing extends Product {
    double price;

    Clothing(double price) {
        this.price = price;
    }

    @Override
    void calculateDiscount() {
        System.out.println("---------- Category: Clothing Item ----------");
        double discount_amount = price * 0.20;
        double final_price = price - discount_amount;

        System.out.println("Original Price: " + price);
        System.out.println("Price after 20% Discount: " + final_price);
    }
}

class Grocery extends Product {
    double price;

    Grocery(double price) {
        this.price = price;
    }

    @Override
    void calculateDiscount() {
        System.out.println("---------- Category: Grocery Item ----------");
        double discount_amount = price * 0.05;
        double final_price = price - discount_amount;

        System.out.println("Original Price: " + price);
        System.out.println("Price after 5% Discount: " + final_price);
    }
}

public class Main {
    public static void main(String[] args) {
        Product p;

        p = new Electronics(25000);
        p.calculateDiscount();

        p = new Clothing(1250);
        p.calculateDiscount();

        p = new Grocery(540);
        p.calculateDiscount();
    }
}
