// Create a class PrintData with overloaded print() methods:
//  Print integer
//  Print string
//  Print double

class PrintData{
    void print(int x){
        System.out.println("Interger...");
    }

    void print(String s){
        System.out.println("String...");
    }

    void print(double d){
        System.out.println("Double...");
    }
}

public class Main {
    public static void main(String[] args) {
        PrintData p = new PrintData();

        p.print(5.5);
        p.print(5);
        p.print("Hello");
        p.print(null);
    }
}