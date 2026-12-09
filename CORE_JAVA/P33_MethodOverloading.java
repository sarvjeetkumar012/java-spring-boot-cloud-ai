package CORE_JAVA;

/**
 * 33. METHOD OVERLOADING - ADVANCED & REAL-WORLD EXAMPLES (Easy to Hard)
 * Compile-time Polymorphism: Same method name, different parameter list
 * (number of parameters, data types, or parameter order).
 */

// Ex1 (Easy): Overloading by parameter count (Addition)
class Adder {
    int sum(int a, int b) {
        return a + b;
    }

    int sum(int a, int b, int c) {
        return a + b + c;
    }
}

// Ex2 (Easy): Overloading by parameter type (Formatter)
class ValueFormatter {
    String format(int value) {
        return "INT[" + value + "]";
    }

    String format(double value) {
        return String.format("DOUBLE[%.2f]", value);
    }

    String format(boolean value) {
        return value ? "YES" : "NO";
    }
}

// Ex3 (Medium): Overloading by parameter order (Booking Service)
class TicketBooking {
    void book(String passenger, int seatNo) {
        System.out.println("Ex3a: Booked seat #" + seatNo + " for " + passenger);
    }

    void book(int seatNo, String passenger) {
        System.out.println("Ex3b: Seat #" + seatNo + " assigned to " + passenger);
    }
}

// Ex4 (Medium): Overloading in a Real-World Discount Engine
class DiscountEngine {
    double apply(double price) {
        return price * 0.95; // Default 5% off
    }

    double apply(double price, double percentOff) {
        return price * (1 - percentOff / 100.0);
    }

    double apply(double price, String couponCode) {
        if ("SAVE20".equalsIgnoreCase(couponCode)) {
            return price * 0.80;
        }
        return price;
    }
}

// Ex5 (Hard): Overload Resolution Priority (Exact -> Widening -> Autoboxing -> Varargs)
class OverloadPriority {
    void resolve(int x) {
        System.out.println("Ex5: 1. Exact match (int): " + x);
    }

    void resolve(long x) {
        System.out.println("Ex5: 2. Widening (long): " + x);
    }

    void resolve(Integer x) {
        System.out.println("Ex5: 3. Autoboxing (Integer): " + x);
    }

    void resolve(int... x) {
        System.out.println("Ex5: 4. Varargs (int...): length=" + x.length);
    }
}

// Ex6 (Hard): Overloading with Inheritance (Subclass adds overloaded methods)
class BaseNotifier {
    void notifyUser(String message) {
        System.out.println("Ex6 [Base]: " + message);
    }
}

class MultiChannelNotifier extends BaseNotifier {
    // Overloads inherited notifyUser(String) with extra parameters
    void notifyUser(String message, String channel) {
        System.out.println("Ex6 [" + channel + "]: " + message);
    }

    void notifyUser(String message, String channel, int retryCount) {
        System.out.println("Ex6 [" + channel + ", retries=" + retryCount + "]: " + message);
    }
}

public class P33_MethodOverloading {

    public static void main(String[] args) {
        // Ex1
        Adder adder = new Adder();
        System.out.println("Ex1: sum(2,3)=" + adder.sum(2, 3) + ", sum(2,3,4)=" + adder.sum(2, 3, 4));

        // Ex2
        ValueFormatter fmt = new ValueFormatter();
        System.out.println("Ex2: " + fmt.format(42) + " | " + fmt.format(3.14159) + " | " + fmt.format(true));

        // Ex3
        TicketBooking booking = new TicketBooking();
        booking.book("Aarav", 12);
        booking.book(15, "Diya");

        // Ex4
        DiscountEngine engine = new DiscountEngine();
        System.out.printf("Ex4: Default=$%.2f, 15%% off=$%.2f, SAVE20=$%.2f%n",
                engine.apply(1000), engine.apply(1000, 15.0), engine.apply(1000, "SAVE20"));

        // Ex5
        OverloadPriority op = new OverloadPriority();
        op.resolve(10);          // Exact int
        op.resolve((short) 10);  // Widens short -> int
        op.resolve(10L);         // Exact long
        op.resolve(1, 2, 3);     // Varargs

        // Ex6
        MultiChannelNotifier notifier = new MultiChannelNotifier();
        notifier.notifyUser("Server up");
        notifier.notifyUser("OTP: 4821", "SMS");
        notifier.notifyUser("Invoice ready", "EMAIL", 3);
    }
}
