package Advance_java;

/**
 * 13. TRY WITH MULTIPLE CATCH BLOCKS (5 Examples: Easy to Hard)
 * Rule: Specific (child) exceptions MUST be caught BEFORE general (parent) exceptions.
 */

// Ex5 helper: Custom exception hierarchy
class AppException extends Exception {
    AppException(String msg) { super(msg); }
}

class ValidationAppException extends AppException {
    ValidationAppException(String msg) { super(msg); }
}

public class P13_MultipleCatch {

    static void processUser(String ageStr) throws AppException {
        if (ageStr == null) throw new AppException("Missing age input");
        int age = Integer.parseInt(ageStr);
        if (age < 18) throw new ValidationAppException("Must be 18+");
    }

    public static void main(String[] args) {
        // Ex1 (Easy): Two separate catch blocks
        try {
            int[] arr = {10, 20, 30};
            System.out.println(arr[4]);
        } catch (ArithmeticException e) {
            System.out.println("Ex1: Math error");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Ex1: Array index out of bounds -> " + e.getMessage());
        }

        // Ex2 (Easy): Specific-to-General catch order (Child -> Parent)
        try {
            String str = null;
            System.out.println(str.toUpperCase());
        } catch (NullPointerException e) {
            System.out.println("Ex2: Caught specific NullPointerException");
        } catch (RuntimeException e) {
            System.out.println("Ex2: Caught general RuntimeException");
        } catch (Exception e) {
            System.out.println("Ex2: Caught root Exception");
        }

        // Ex3 (Medium): Multi-catch block (Java 7+ using | operator)
        String[] inputs = {"10", "0", "abc"};
        for (String val : inputs) {
            try {
                int num = Integer.parseInt(val);
                System.out.println("Ex3: 100 / " + num + " = " + (100 / num));
            } catch (NumberFormatException | ArithmeticException e) {
                System.out.println("Ex3 (Multi-catch): Invalid input '" + val + "' -> " + e.getClass().getSimpleName());
            }
        }

        // Ex4 (Medium): Multiple catches + finally cleanup
        try {
            String data = "99";
            int idx = Integer.parseInt(data);
            int[] small = new int[2];
            small[idx] = 5;
        } catch (NumberFormatException e) {
            System.out.println("Ex4: Bad number");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Ex4: Index too large -> " + e.getMessage());
        } finally {
            System.out.println("Ex4: Cleanup complete.");
        }

        // Ex5 (Hard): Custom exception hierarchy with multiple catches
        try {
            processUser("15");
        } catch (ValidationAppException e) {
            System.out.println("Ex5 (Validation error): " + e.getMessage());
        } catch (AppException e) {
            System.out.println("Ex5 (General App error): " + e.getMessage());
        }
    }
}
