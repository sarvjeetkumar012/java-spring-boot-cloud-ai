package CORE_JAVA;

/**
 * 5. RELATIONAL OPERATORS IN JAVA
 * Demonstrates ==, !=, >, <, >=, <= with numbers, chars, and objects.
 */
public class P05_RelationalOperators {

    public static void main(String[] args) {
        int a = 15;
        int b = 25;

        System.out.println("=== Relational Operators (a = " + a + ", b = " + b + ") ===");
        System.out.println("a == b (Equal to): " + (a == b));
        System.out.println("a != b (Not equal to): " + (a != b));
        System.out.println("a > b  (Greater than): " + (a > b));
        System.out.println("a < b  (Less than): " + (a < b));
        System.out.println("a >= b (Greater or equal): " + (a >= b));
        System.out.println("a <= b (Less or equal): " + (a <= b));

        // Comparing different numeric types
        int x = 10;
        double y = 10.0;
        System.out.println("\nint 10 == double 10.0: " + (x == y));

        // Comparing characters (compares Unicode/ASCII values)
        char c1 = 'A'; // 65
        char c2 = 'Z'; // 90
        System.out.println("'A' < 'Z': " + (c1 < c2));

        // Comparing booleans (only == and != are valid)
        boolean flag1 = true;
        boolean flag2 = false;
        System.out.println("flag1 != flag2: " + (flag1 != flag2));
    }
}
