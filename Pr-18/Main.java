// Write a program to show method hiding vs method overriding using static methods.
class Parent {

    // Static method will be hidden
    static void show() {
        System.out.println("Parent static method");
    }

    // Instance method will be overridden)
    void display() {
        System.out.println("Parent instance method");
    }
}

class Child extends Parent {

    // Method Hiding not overriding
    static void show() {
        System.out.println("Child static method");
    }

    // Method Overriding
    @Override
    void display() {
        System.out.println("Child instance method");
    }
}

public class Main {
    public static void main(String[] args) {

        Parent obj = new Child();  

        // Static method call
        obj.show(); // calls Parent version method hiding

        // Instance method call
        obj.display(); // calls Child version method overriding
    }
}