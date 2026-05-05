// Write a program to overload a method area() for:
//  Circle
//  Rectangle
//  Triangle
class AreaCalculator {

    double area(double radius) {
        return Math.PI * radius * radius;
    }

    double area(double length, double width) {
        return length * width;
    }

    double area(double base, double height, boolean isTriangle) {
        return 0.5 * base * height;
    }
}

public class Main {
    public static void main(String[] args) {
        AreaCalculator obj = new AreaCalculator();

        System.out.println("Area of Circle: " + obj.area(5));
        System.out.println("Area of Rectangle: " + obj.area(10, 4));
        System.out.println("Area of Triangle: " + obj.area(6, 3, true));
    }
}
