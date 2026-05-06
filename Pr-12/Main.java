// Write a program to demonstrate upcasting and dynamic method dispatch

class Animal{
    void sound(){
        System.out.println("Animal Is Making Sound...");
    }
}

class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("Dog is Making Sound");
    }
}

class Cat extends Animal{
    @Override
    void sound(){
        System.out.println("Cat is Making Sound");
    }
}

class Main{
    public static void main(String[] args) {
        Animal a;
        a = new Dog();
        a.sound();

        a = new Cat();
        a.sound();
    }
}