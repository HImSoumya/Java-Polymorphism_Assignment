// Design a notification system:
// Base class: Notification
// Subclasses: Email, SMS, Push
// 👉 Override send() method.

class Notification {
    void send() {
        System.out.println("Sending generic notification...");
    }
}

class Email extends Notification {
    @Override
    void send() {
        System.out.println("Sending Email notification...");
    }
}

class SMS extends Notification {
    @Override
    void send() {
        System.out.println("Sending SMS notification...");
    }
}

class Push extends Notification {
    @Override
    void send() {
        System.out.println("Sending Push notification...");
    }
}

public class Main {
    public static void main(String[] args) {

        Notification n;

        n = new Email();   
        n.send();

        n = new SMS();
        n.send();

        n = new Push();
        n.send();
    }
}
