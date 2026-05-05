// Create a class Shape with method draw().
// // Override it in Circle and Square.
class Shape{
    void draw(){
        System.out.println("Drawing a Shape...");
    }
}

class Circle extends Shape{
    @Override
    void draw(){
        System.out.println("Drawing a Circle...");
    }
}

class Square extends Shape{
    @Override
    void draw(){
        System.out.println("Drawing a Square...");
    }
}

public class Main {
    public static void main(String[] args) {
        Circle c = new Circle();
        Square s = new Square();
        
        c.draw();
        s.draw();
    }
}