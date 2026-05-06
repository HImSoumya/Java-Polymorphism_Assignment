// Write a program to demonstrate method overriding with super keyword.
class Parent{
    void display(){
        System.out.println("Parent Class Method.");
    }
}

class Child extends Parent{
    @Override
    void display(){
        super.display();//Calling parent method using super keyword inside child method...
        System.out.println("Overridden Parent Method in Child Class");
    }
}
public class Main {
    public static void main(String[] args) {
        Child c = new Child();
        c.display();
    }
}
