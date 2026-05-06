// 14.
// Demonstrate covariant return type using method overriding.

class Math {
    Number sum(double x, double y) {
        System.out.println("Parent method called");
        return x + y;
    }
}

class Calculation extends Math {
    @Override
    Double sum(double x, double y) {
        System.out.println("Child method called");
        return x + y;
    }
}

public class Main {
    public static void main(String[] args) {

        Math obj = new Calculation();  
        Number result = obj.sum(10.5, 5.5);

        System.out.println("Result: " + result);
    }
}
