// Write a program showing runtime polymorphism using Animal → Dog.
class Animal{
    void sound(){
        System.out.println("Animal Sound...");
    }
}

class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("Dog is Barking...");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal d = new Dog();
        d.sound(); //Method decided at runtime
    }
}