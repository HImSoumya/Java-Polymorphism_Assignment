// 9.
// Create a class Bank with method interestRate().
// Override in:
// SBI
// ICICI
// HDFC

class Bank {
    double interestRate() {
        return 5.0; // default rate
    }
}

class SBI extends Bank {
    @Override
    double interestRate() {
        return 6.5;
    }
}

class ICICI extends Bank {
    @Override
    double interestRate() {
        return 7.0;
    }
}

class HDFC extends Bank {
    @Override
    double interestRate() {
        return 6.8;
    }
}

public class Main {
    public static void main(String[] args) {

        Bank b1 = new SBI();
        Bank b2 = new ICICI();
        Bank b3 = new HDFC();

        System.out.println("SBI Interest Rate: " + b1.interestRate() + "%");
        System.out.println("ICICI Interest Rate: " + b2.interestRate() + "%");
        System.out.println("HDFC Interest Rate: " + b3.interestRate() + "%");
    }
}
