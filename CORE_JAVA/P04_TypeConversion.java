package CORE_JAVA;

/**
 * 4. TYPE CONVERSION AND CASTING IN JAVA
 * Demonstrates Widening (Implicit), Narrowing (Explicit), Type Promotion, and String conversions.
 */
public class P04_TypeConversion {

    public static void main(String[] args) {
        // 1. Widening / Implicit Conversion (Smaller -> Larger)
        // byte -> short -> int -> long -> float -> double
        byte b = 42;
        int i = b;          // byte to int (automatic)
        long l = i;         // int to long (automatic)
        float f = l;        // long to float (automatic)
        double d = f;       // float to double (automatic)

        System.out.println("=== 1. Widening (Implicit) ===");
        System.out.println("byte: " + b + " -> int: " + i + " -> long: " + l + " -> double: " + d);

        // 2. Narrowing / Explicit Casting (Larger -> Smaller)
        double price = 99.87;
        int roundedPrice = (int) price; // Fractional part truncated

        int bigNum = 130;
        byte overflowByte = (byte) bigNum; // Overflow: 130 - 256 = -126

        System.out.println("\n=== 2. Narrowing (Explicit) ===");
        System.out.println("double 99.87 cast to int: " + roundedPrice);
        System.out.println("int 130 cast to byte (overflow): " + overflowByte);

        // 3. Char <-> Int Conversion (ASCII / Unicode)
        char ch = 'A';
        int ascii = ch;         // Implicit char to int (65)
        char nextChar = (char) (ascii + 2); // Explicit int to char ('C')

        System.out.println("\n=== 3. Char <-> Int ===");
        System.out.println("'A' as int: " + ascii);
        System.out.println("67 as char: " + nextChar);

        // 4. Type Promotion in Expressions
        byte x = 10;
        byte y = 20;
        // byte z = x * y; // Compile error: byte*byte promotes to int
        int z = x * y;
        double mixed = x + 5.5f + 10.25; // Promoted to double

        System.out.println("\n=== 4. Type Promotion ===");
        System.out.println("byte * byte promoted to int: " + z);
        System.out.println("Mixed expression promoted to double: " + mixed);

        // 5. String <-> Primitive Conversions
        String numStr = "250";
        int parsedInt = Integer.parseInt(numStr);
        double parsedDouble = Double.parseDouble("45.67");
        String backToStr = String.valueOf(parsedInt);

        System.out.println("\n=== 5. String <-> Primitive ===");
        System.out.println("Parsed int + 50: " + (parsedInt + 50));
        System.out.println("Parsed double: " + parsedDouble);
        System.out.println("Int back to String: " + backToStr);
    }
}
