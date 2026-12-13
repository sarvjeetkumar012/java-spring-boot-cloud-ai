package ADVANCE_JAVA;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * 9. TYPES OF INTERFACES IN JAVA (5 Examples: Easy to Hard)
 * 1. Normal Interface (2+ abstract methods)
 * 2. Marker Interface (0 methods - tagging)
 * 3. Functional Interface (exactly 1 abstract method - SAM)
 * 4. Built-in Functional Interfaces (Predicate, Function, Consumer, Supplier)
 * 5. Nested & Sealed Interfaces (Java 17+)
 */

// Ex1 (Easy): Normal Interface (multiple abstract methods)
interface DatabaseClient {
    void connect();
    void disconnect();
}

class PostgresClient implements DatabaseClient {
    @Override
    public void connect() { System.out.println("Ex1 (Normal Interface): Connected to PostgreSQL."); }

    @Override
    public void disconnect() { System.out.println("Ex1 (Normal Interface): Disconnected."); }
}

// Ex2 (Easy): Marker Interface (no methods, used as a metadata tag)
interface Auditable {
}

class Invoice implements Auditable {
    int id = 101;
}

// Ex3 (Medium): Functional Interface (Single Abstract Method)
@FunctionalInterface
interface StringTransformer {
    String transform(String input);
}

// Ex5 (Hard): Nested Interface & Sealed Interface (Java 17+)
class OuterConfig {
    interface ChangeListener {
        void onChange(String key);
    }
}

sealed interface AuthResult permits AuthSuccess, AuthFailure {
}

final class AuthSuccess implements AuthResult {
    String user = "aarav";
}

final class AuthFailure implements AuthResult {
    String reason = "Invalid token";
}

public class P09_TypesOfInterface {

    public static void main(String[] args) {
        // Ex1: Normal Interface
        DatabaseClient db = new PostgresClient();
        db.connect();
        db.disconnect();

        // Ex2: Marker Interface check
        Invoice inv = new Invoice();
        if (inv instanceof Auditable) {
            System.out.println("Ex2 (Marker Interface): Invoice #" + inv.id + " marked for audit.");
        }

        // Ex3: Custom Functional Interface + Lambda
        StringTransformer shout = s -> s.trim().toUpperCase() + "!";
        System.out.println("Ex3 (Functional Interface): " + shout.transform("  hello java "));

        // Ex4 (Medium/Hard): Built-in Functional Interfaces (java.util.function)
        Predicate<Integer> isAdult = age -> age >= 18;
        Function<String, Integer> strLen = String::length;
        Consumer<String> printer = msg -> System.out.println("Ex4 (Consumer): " + msg);
        Supplier<Double> randomNum = Math::random;

        printer.accept("isAdult(21)=" + isAdult.test(21)
                + ", len('Java')=" + strLen.apply("Java")
                + ", random=" + String.format("%.2f", randomNum.get()));

        // Ex5: Nested Interface + Sealed Interface pattern matching
        OuterConfig.ChangeListener listener = key -> System.out.println("Ex5 (Nested Interface): Changed -> " + key);
        listener.onChange("server.port");

        AuthResult result = new AuthSuccess();
        if (result instanceof AuthSuccess s) {
            System.out.println("Ex5 (Sealed Interface): Welcome " + s.user);
        } else if (result instanceof AuthFailure f) {
            System.out.println("Ex5 (Sealed Interface): Failed - " + f.reason);
        }
    }
}
