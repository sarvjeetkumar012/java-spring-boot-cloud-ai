package ADVANCE_JAVA;

/**
 * 4. INTERFACE IN JAVA (5 Examples: Easy to Hard)
 * Covers: Basic Interface, Multiple Inheritance via Interfaces,
 * default & static methods (Java 8+), private methods (Java 9+),
 * and Functional Interface with Lambda.
 */

// Ex1 (Easy): Basic Interface & Implementation
interface RemoteControl {
    int MAX_VOLUME = 100; // Implicitly public static final

    void powerOn();       // Implicitly public abstract
    void volumeUp();
}

class SmartTV implements RemoteControl {
    private int volume = 20;

    @Override
    public void powerOn() {
        System.out.println("Ex1: SmartTV is ON.");
    }

    @Override
    public void volumeUp() {
        if (volume < MAX_VOLUME) volume += 5;
        System.out.println("Ex1: TV Volume = " + volume);
    }
}

// Ex2 (Easy): Multiple Interface Implementation (Java's way of multiple inheritance)
interface Camera {
    void takePhoto();
}

interface MusicPlayer {
    void playTrack(String song);
}

class SmartPhoneDevice implements Camera, MusicPlayer {
    @Override
    public void takePhoto() {
        System.out.println("Ex2: Photo captured (48MP).");
    }

    @Override
    public void playTrack(String song) {
        System.out.println("Ex2: Playing '" + song + "'");
    }
}

// Ex3 (Medium): default and static methods in Interface (Java 8+)
interface PaymentGateway {
    void process(double amount);

    default void printReceipt(double amount) {
        System.out.println("Ex3 (default method): Receipt for $" + amount);
    }

    static boolean isValidAmount(double amount) {
        return amount > 0;
    }
}

class StripeGateway implements PaymentGateway {
    @Override
    public void process(double amount) {
        System.out.println("Ex3: Charged $" + amount + " via Stripe.");
    }
}

// Ex4 (Medium): private helper method inside an Interface (Java 9+)
interface AuditLogger {
    default void logInfo(String msg) {
        log("INFO", msg);
    }

    default void logError(String msg) {
        log("ERROR", msg);
    }

    private void log(String level, String msg) {
        System.out.println("Ex4 [" + level + "]: " + msg);
    }
}

class OrderService implements AuditLogger {
    void placeOrder() {
        logInfo("Order #101 created.");
        logError("Inventory low warning.");
    }
}

// Ex5 (Hard): Functional Interface (@FunctionalInterface) + Lambda Expression
@FunctionalInterface
interface PriceRule {
    double apply(double price);
}

public class P04_Interface {

    static double checkout(double price, PriceRule rule) {
        return rule.apply(price);
    }

    public static void main(String[] args) {
        // Ex1
        RemoteControl tv = new SmartTV();
        tv.powerOn();
        tv.volumeUp();

        // Ex2
        SmartPhoneDevice phone = new SmartPhoneDevice();
        phone.takePhoto();
        phone.playTrack("Focus Flow");

        // Ex3
        double amt = 250.0;
        if (PaymentGateway.isValidAmount(amt)) {
            PaymentGateway gw = new StripeGateway();
            gw.process(amt);
            gw.printReceipt(amt);
        }

        // Ex4
        new OrderService().placeOrder();

        // Ex5: Passing behavior via Lambda
        double finalPrice = checkout(1000.0, p -> p * 0.80); // 20% off
        System.out.println("Ex5 (Functional Interface + Lambda): Final Price = $" + finalPrice);
    }
}
