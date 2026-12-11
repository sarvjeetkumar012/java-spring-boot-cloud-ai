package CORE_JAVA;

/**
 * 36. FINAL KEYWORD IN JAVA (5 Examples: Easy to Hard)
 * - final variable: constant (cannot be reassigned)
 * - final method: cannot be overridden by subclasses
 * - final class: cannot be extended (inherited)
 */

// Ex3 (Medium): Blank final variable (initialized once in constructor)
class Passport {
    private final String passportNumber; // Blank final

    Passport(String passportNumber) {
        this.passportNumber = passportNumber;
    }

    String getPassportNumber() {
        return passportNumber;
    }
}

// Ex4 (Medium): final method cannot be overridden
class SecurityKernel {
    final void authenticate() {
        System.out.println("Ex4: Core authentication verified (cannot be overridden).");
    }

    void logAccess() {
        System.out.println("Ex4: Standard access logged.");
    }
}

class CustomKernel extends SecurityKernel {
    @Override
    void logAccess() {
        System.out.println("Ex4: Custom access logged.");
    }
    // Attempting to override authenticate() causes a compile error!
}

// Ex5 (Hard): final class (Immutable / Non-extendable)
final class MathConstants {
    public static final double GRAVITY = 9.80665;
    public static final double SPEED_OF_LIGHT = 299_792_458;

    private MathConstants() {} // Prevent instantiation

    public static double potentialEnergy(double mass, double height) {
        return mass * GRAVITY * height;
    }
}

public class P36_FinalKeyword {

    // Ex1 (Easy): final primitive constant
    static final int MAX_RETRIES = 3;

    static void printLimit(final int limit) {
        // limit = 10; // Compile error: final parameter cannot be reassigned
        System.out.println("Ex1: MAX_RETRIES=" + MAX_RETRIES + ", final param limit=" + limit);
    }

    public static void main(String[] args) {
        // Ex1: final primitive & parameter
        printLimit(5);

        // Ex2 (Easy/Medium): final reference variable (reference is fixed, object state can change)
        final StringBuilder sb = new StringBuilder("Core");
        sb.append(" Java"); // Allowed! Modifying the object, not reassigning 'sb'
        // sb = new StringBuilder("Other"); // Compile error!
        System.out.println("Ex2 (final reference): " + sb);

        // Ex3: Blank final initialized in constructor
        Passport p1 = new Passport("IND-998877");
        System.out.println("Ex3 (Blank final): " + p1.getPassportNumber());

        // Ex4: final method
        CustomKernel kernel = new CustomKernel();
        kernel.authenticate();
        kernel.logAccess();

        // Ex5: final class with static final constants
        System.out.printf("Ex5 (final class): PE = %.2f J%n", MathConstants.potentialEnergy(10, 5));
    }
}
