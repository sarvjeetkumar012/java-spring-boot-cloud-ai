package CORE_JAVA;

/**
 * 2. DATA TYPES IN JAVA
 * Demonstrates all 8 Primitive Data Types and Non-Primitive (Reference) Data Types.
 */
public class P02_DataTypes {

    public static void main(String[] args) {
        // --- PRIMITIVE DATA TYPES (8 Types) ---

        // 1. byte (1 byte: -128 to 127)
        byte byteVal = 120;

        // 2. short (2 bytes: -32,768 to 32,767)
        short shortVal = 30000;

        // 3. int (4 bytes: -2^31 to 2^31 - 1)
        int intVal = 100000;

        // 4. long (8 bytes: suffix 'L' required for large values)
        long longVal = 9876543210L;

        // 5. float (4 bytes: suffix 'f' required, ~6-7 decimal digits)
        float floatVal = 12.345f;

        // 6. double (8 bytes: default for decimals, ~15 decimal digits)
        double doubleVal = 123.4567890123;

        // 7. char (2 bytes: single Unicode character in single quotes)
        char charVal = 'J';
        char unicodeChar = '\u0041'; // 'A'

        // 8. boolean (true or false)
        boolean isJavaFun = true;

        System.out.println("=== Primitive Data Types ===");
        System.out.println("byte: " + byteVal);
        System.out.println("short: " + shortVal);
        System.out.println("int: " + intVal);
        System.out.println("long: " + longVal);
        System.out.println("float: " + floatVal);
        System.out.println("double: " + doubleVal);
        System.out.println("char: " + charVal + ", unicode: " + unicodeChar);
        System.out.println("boolean: " + isJavaFun);

        // --- NON-PRIMITIVE (REFERENCE) DATA TYPES ---

        // 1. String
        String greeting = "Hello, Java!";

        // 2. Array
        int[] numbers = {10, 20, 30, 40};

        // 3. Class / Object
        P02_DataTypes obj = new P02_DataTypes();

        System.out.println("\n=== Non-Primitive Data Types ===");
        System.out.println("String: " + greeting);
        System.out.println("Array element[0]: " + numbers[0] + ", length: " + numbers.length);
        System.out.println("Object reference: " + obj.getClass().getSimpleName());
    }
}
