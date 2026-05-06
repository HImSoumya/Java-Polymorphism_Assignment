// Create a class Payment with method pay().
// Override in:
// UPI
// CreditCard
// DebitCard

class Payment {
    void pay() {
        System.out.println("Processing Payment...");
    }
}

class UPI extends Payment {
    @Override
    void pay() {
        System.out.println("Processing Payment Using UPI...");
    }
}

class CreditCard extends Payment {
    @Override
    void pay() {
        System.out.println("Processing Payment Using Credit Card...");
    }
}

class DebitCard extends Payment {
    @Override
    void pay() {
        System.out.println("Processing Payment Using Debit Card...");
    }
}

public class Main {
    public static void main(String[] args) {
        Payment p;

        p = new UPI();
        p.pay();

        p = new CreditCard();
        p.pay();

        p = new DebitCard();
        p.pay();
    }
}
