package Advance_java;

/**
 * 14. THROW KEYWORD IN EXCEPTION HANDLING (5 Examples: Easy to Hard)
 * 'throw' explicitly creates and throws a single exception object at runtime.
 */

// Ex4 (Medium): Custom Unchecked Exception
class InsufficientFundsException extends RuntimeException {
    InsufficientFundsException(String message) {
        super(message);
    }
}

public class P14_ThrowKeyword {

    // Ex1 (Easy): Throwing built-in IllegalArgumentException
    static void checkAge(int age) {
        if (age < 18) {
            throw new IllegalArgumentException("Age must be at least 18, got: " + age);
        }
        System.out.println("Ex1: Access granted for age " + age);
    }

    // Ex2 (Easy): Throwing ArithmeticException explicitly
    static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Divisor cannot be zero!");
        }
        return a / b;
    }

    // Ex3 (Medium): Re-throwing an exception after logging
    static void processPayment(String amountStr) {
        try {
            double amt = Double.parseDouble(amountStr);
            if (amt <= 0) {
                throw new IllegalArgumentException("Amount must be positive");
            }
        } catch (RuntimeException e) {
            System.out.println("Ex3 (Log before re-throw): " + e.getMessage());
            throw e; // Re-throws the same exception to caller
        }
    }

    // Ex4 (Medium): Throwing custom exception in banking logic
    static void withdraw(double balance, double amount) {
        if (amount > balance) {
            throw new InsufficientFundsException("Requested $" + amount + " exceeds balance $" + balance);
        }
        System.out.println("Ex4: Withdrawn $" + amount);
    }

    // Ex5 (Hard): Multi-rule registration validator using throw
    static void registerUser(String username, String password) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be blank");
        }
        if (password == null || password.length() < 8) {
            throw new SecurityException("Password must be at least 8 characters");
        }
        System.out.println("Ex5: Registered user '" + username + "' successfully!");
    }

    public static void main(String[] args) {
        // Ex1
        try {
            checkAge(15);
        } catch (IllegalArgumentException e) {
            System.out.println("Ex1 Caught: " + e.getMessage());
        }

        // Ex2
        try {
            System.out.println(divide(10, 0));
        } catch (ArithmeticException e) {
            System.out.println("Ex2 Caught: " + e.getMessage());
        }

        // Ex3
        try {
            processPayment("-50");
        } catch (IllegalArgumentException e) {
            System.out.println("Ex3 Caller Caught: " + e.getMessage());
        }

        // Ex4
        try {
            withdraw(500, 800);
        } catch (InsufficientFundsException e) {
            System.out.println("Ex4 Caught: " + e.getMessage());
        }

        // Ex5
        try {
            registerUser("aarav", "1234");
        } catch (IllegalArgumentException | SecurityException e) {
            System.out.println("Ex5 Validation Failed: " + e.getMessage());
        }
    }
}
