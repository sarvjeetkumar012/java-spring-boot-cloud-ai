package Advance_java;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;

/**
 * 12. EXCEPTION HANDLING USING TRY-CATCH (5 Examples: Easy to Hard)
 */
public class P12_TryCatch {

    // Ex5 helper: Graceful fallback when parsing user input
    static int safeParseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    public static void main(String[] args) {
        // Ex1 (Easy): Basic try-catch
        try {
            int div = 50 / 0;
            System.out.println("Result: " + div);
        } catch (ArithmeticException e) {
            System.out.println("Ex1: Caught division by zero -> " + e.getMessage());
        }
        System.out.println("Ex1: Program continues normally after catch.");

        // Ex2 (Easy): try-catch-finally (finally ALWAYS runs)
        try {
            String s = "Java";
            System.out.println("Ex2: charAt(1) = " + s.charAt(1));
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Ex2: Index error");
        } finally {
            System.out.println("Ex2: finally block executed (cleanup).");
        }

        // Ex3 (Medium): Nested try-catch
        try {
            int[] nums = {10, 20};
            try {
                int x = nums[0] / 0;
                System.out.println(x);
            } catch (ArithmeticException inner) {
                System.out.println("Ex3 (Inner catch): " + inner.getMessage());
            }
            System.out.println(nums[5]); // Handled by outer catch
        } catch (ArrayIndexOutOfBoundsException outer) {
            System.out.println("Ex3 (Outer catch): " + outer.getMessage());
        }

        // Ex4 (Medium): try-with-resources (auto-closes AutoCloseable resources)
        try (BufferedReader br = new BufferedReader(new StringReader("Line 1\nLine 2"))) {
            System.out.println("Ex4 (try-with-resources): Read -> " + br.readLine());
        } catch (IOException e) {
            System.out.println("Ex4: IO Error -> " + e.getMessage());
        }

        // Ex5 (Hard): Real-world safe fallback helper
        int port = safeParseInt("invalid_port", 8080);
        System.out.println("Ex5: Resolved server port = " + port);
    }
}
