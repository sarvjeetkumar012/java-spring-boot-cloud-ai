package CORE_JAVA;

/**
 * 3. LITERALS IN JAVA
 * Demonstrates Integer, Floating-Point, Character, String, Boolean, and Null literals.
 */
public class P03_Literals {

    public static void main(String[] args) {
        // 1. Integer Literals (Decimal, Binary, Octal, Hexadecimal)
        int decimal = 100;          // Base 10
        int binary = 0b1100100;     // Base 2 (prefix 0b) -> 100
        int octal = 0144;           // Base 8 (prefix 0) -> 100
        int hex = 0x64;             // Base 16 (prefix 0x) -> 100
        int withUnderscore = 1_00_000; // Underscores for readability

        System.out.println("=== Integer Literals ===");
        System.out.println("Decimal: " + decimal);
        System.out.println("Binary (0b1100100): " + binary);
        System.out.println("Octal (0144): " + octal);
        System.out.println("Hex (0x64): " + hex);
        System.out.println("With Underscore (1_00_000): " + withUnderscore);

        // 2. Floating-Point Literals
        float f = 3.14f;
        double d1 = 99.99;
        double scientific = 1.25e3; // 1.25 * 10^3 = 1250.0

        System.out.println("\n=== Floating-Point Literals ===");
        System.out.println("Float: " + f);
        System.out.println("Double: " + d1);
        System.out.println("Scientific (1.25e3): " + scientific);

        // 3. Character Literals & Escape Sequences
        char letter = 'A';
        char digit = '7';
        char tab = '\t';
        char newline = '\n';
        char unicode = '\u2605'; // Star symbol

        System.out.println("\n=== Character Literals ===");
        System.out.println("Letter: " + letter + ", Digit: " + digit + ", Unicode: " + unicode);
        System.out.print("Line1" + tab + "Tabbed" + newline + "Line2\n");

        // 4. String Literals
        String text = "Core Java Programming";
        System.out.println("\nString Literal: " + text);

        // 5. Boolean Literals
        boolean active = true;
        boolean deleted = false;
        System.out.println("Boolean Literals: " + active + ", " + deleted);

        // 6. Null Literal (for reference types only)
        String emptyRef = null;
        System.out.println("Null Literal: " + emptyRef);
    }
}
