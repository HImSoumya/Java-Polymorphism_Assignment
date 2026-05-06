
// Create a class Shape and override calculateArea() in:
// Circle
// Rectangle
// Triangle
// 👉 Take input from user.
import java.util.*;

class Shape {
    void calculateArea() {
        System.out.println("Calculating area...");
    }
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    void calculateArea() {
        double area = Math.PI * radius * radius;
        System.out.println("Area of Circle: " + area);
    }
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    void calculateArea() {
        double area = length * width;
        System.out.println("Area of Rectangle: " + area);
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    void calculateArea() {
        double area = 0.5 * base * height;
        System.out.println("Area of Triangle: " + area);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Shape shape; // Parent reference

        System.out.println("Select a shape to calculate area:");
        System.out.print("C for Circle, R for Rectangle, T for Triangle: ");
        String choice = sc.next().toUpperCase();

        switch (choice) {

            case "C":
                System.out.print("Enter radius: ");
                double r = sc.nextDouble();
                shape = new Circle(r);   // Upcasting
                shape.calculateArea();
                break;

            case "R":
                System.out.print("Enter length: ");
                double l = sc.nextDouble();
                System.out.print("Enter width: ");
                double w = sc.nextDouble();
                shape = new Rectangle(l, w);
                shape.calculateArea();
                break;

            case "T":
                System.out.print("Enter base: ");
                double b = sc.nextDouble();
                System.out.print("Enter height: ");
                double h = sc.nextDouble();
                shape = new Triangle(b, h);
                shape.calculateArea();
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}