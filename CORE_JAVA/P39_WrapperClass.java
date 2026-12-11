package CORE_JAVA;

import java.util.ArrayList;

/**
 * 39. WRAPPER CLASSES IN JAVA (5 Examples: Easy to Hard)
 * Primitive -> Wrapper: byte->Byte, short->Short, int->Integer, long->Long,
 * float->Float, double->Double, char->Character, boolean->Boolean
 */
public class P39_WrapperClass {

    public static void main(String[] args) {
        // Ex1 (Easy): Autoboxing (primitive -> Wrapper) & Unboxing (Wrapper -> primitive)
        int primitive = 42;
        Integer boxed = primitive;       // Autoboxing
        int unboxed = boxed;             // Unboxing
        Double dObj = 99.5;
        Boolean bObj = Boolean.TRUE;
        System.out.println("Ex1: boxed=" + boxed + ", unboxed=" + unboxed + ", dObj=" + dObj + ", bObj=" + bObj);

        // Ex2 (Easy): Parsing Strings & Converting back to String
        int parsed = Integer.parseInt("2026");
        double price = Double.parseDouble("49.95");
        String binaryStr = Integer.toBinaryString(10);
        System.out.println("Ex2: parsed=" + parsed + ", price=" + price + ", 10 in binary=" + binaryStr);

        // Ex3 (Medium): Wrapper Utility Methods & Constants
        System.out.println("Ex3: Integer MAX=" + Integer.MAX_VALUE + ", MIN=" + Integer.MIN_VALUE);
        System.out.println("Ex3: Is '7' digit? " + Character.isDigit('7')
                + ", Is 'a' letter? " + Character.isLetter('a'));

        // Ex4 (Medium): Collections require Wrapper Classes (generics don't allow primitives)
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(85); // Autoboxed to Integer
        marks.add(92);
        marks.add(78);
        int sum = 0;
        for (int m : marks) { // Auto-unboxed to int
            sum += m;
        }
        System.out.println("Ex4: ArrayList<Integer> sum = " + sum);

        // Ex5 (Hard): Integer Cache (-128 to 127) Trap & Null Unboxing Safety
        Integer a = 100, b = 100;     // Cached! Same object reference
        Integer x = 200, y = 200;     // Outside cache! Different objects
        System.out.println("Ex5: 100 == 100 -> " + (a == b) + " (cached)");
        System.out.println("Ex5: 200 == 200 -> " + (x == y) + ", 200.equals(200) -> " + x.equals(y));

        Integer nullableScore = null;
        int safeScore = (nullableScore != null) ? nullableScore : 0; // Prevents NullPointerException on unboxing
        System.out.println("Ex5: Safe unboxed score = " + safeScore);
    }
}
