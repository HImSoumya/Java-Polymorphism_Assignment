// 4.
// Write a program to demonstrate method overloading using different parameter types.
class Calculator {

    // Method with int parameters
    int add(int a, int b) {
        return a + b;
    }

    // Method with double parameters
    double add(double a, double b) {
        return a + b;
    }

    // Method with String parameters
    String add(String a, String b) {
        return a + b; // concatenation
    }
}

public class Main {
    public static void main(String[] args) {
        Calculator obj = new Calculator();

        System.out.println("Sum of integers: " + obj.add(10, 20));
        System.out.println("Sum of double values: " + obj.add(10.5, 20.3));
        System.out.println("Concatenation of strings: " + obj.add("Hello ", "World"));
    }
}