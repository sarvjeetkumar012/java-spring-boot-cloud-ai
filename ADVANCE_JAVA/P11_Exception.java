package Advance_java;

import java.io.FileReader;
import java.io.IOException;

/**
 * 11. EXCEPTIONS IN JAVA (5 Examples: Easy to Hard)
 * Covers: Unchecked (Runtime) Exceptions, Checked (Compile-time) Exceptions,
 * and the Throwable -> Exception / Error hierarchy.
 */
public class P11_Exception {

    public static void main(String[] args) {
        // Ex1 (Easy): ArithmeticException (Unchecked)
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Ex1 (ArithmeticException): " + e.getMessage());
        }

        // Ex2 (Easy): NullPointerException (Unchecked)
        try {
            String text = null;
            System.out.println(text.length());
        } catch (NullPointerException e) {
            System.out.println("Ex2 (NullPointerException): Cannot call method on null");
        }

        // Ex3 (Medium): ArrayIndexOutOfBoundsException & NumberFormatException (Unchecked)
        try {
            int[] arr = {1, 2, 3};
            System.out.println(arr[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Ex3a (ArrayIndexOutOfBounds): " + e.getMessage());
        }

        try {
            int num = Integer.parseInt("abc");
            System.out.println(num);
        } catch (NumberFormatException e) {
            System.out.println("Ex3b (NumberFormatException): " + e.getMessage());
        }

        // Ex4 (Medium): Checked Exception (IOException - compiler forces handling)
        try (FileReader reader = new FileReader("non_existent_file.txt")) {
            reader.read();
        } catch (IOException e) {
            System.out.println("Ex4 (Checked IOException): " + e.getClass().getSimpleName() + " handled");
        }

        // Ex5 (Hard): Throwable Hierarchy Check (Exception vs Error)
        Throwable t = new IllegalStateException("Invalid state");
        System.out.println("Ex5: Is Exception? " + (t instanceof Exception)
                + ", Is RuntimeException? " + (t instanceof RuntimeException)
                + ", Is Error? " + (t instanceof Error));
    }
}
