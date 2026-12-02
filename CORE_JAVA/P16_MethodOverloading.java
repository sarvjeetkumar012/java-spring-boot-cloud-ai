package CORE_JAVA;

/**
 * 16. METHOD OVERLOADING (6 Examples: Easy to Hard)
 * Same method name, different parameter list (count, type, or order).
 */
public class P16_MethodOverloading {

    // Ex1 (Easy): Different number of parameters
    static int multiply(int a, int b) {
        return a * b;
    }

    static int multiply(int a, int b, int c) {
        return a * b * c;
    }

    // Ex2 (Easy): Different parameter types
    static double multiply(double a, double b) {
        return a * b;
    }

    // Ex3 (Medium): Different parameter order
    static void printInfo(String name, int age) {
        System.out.println("Ex3a: Name=" + name + ", Age=" + age);
    }

    static void printInfo(int age, String name) {
        System.out.println("Ex3b: Age=" + age + ", Name=" + name);
    }

    // Ex4 (Medium): Overloading Area Calculator (Circle, Rectangle, Triangle)
    static double area(double radius) {
        return Math.PI * radius * radius;
    }

    static double area(double length, double width) {
        return length * width;
    }

    static double area(double base, double height, boolean isTriangle) {
        return isTriangle ? 0.5 * base * height : base * height;
    }

    // Ex5 (Hard): Type Promotion in Overloading (byte -> int -> long -> double)
    static void testPromotion(int x) {
        System.out.println("Ex5: Called testPromotion(int): " + x);
    }

    static void testPromotion(double x) {
        System.out.println("Ex5: Called testPromotion(double): " + x);
    }

    // Ex6 (Hard): Overloading with Varargs vs Exact Match
    static void log(String msg) {
        System.out.println("Ex6 (Exact): " + msg);
    }

    static void log(String... msgs) {
        System.out.println("Ex6 (Varargs): count=" + msgs.length);
    }

    public static void main(String[] args) {
        System.out.println("Ex1a: 2 * 3 = " + multiply(2, 3));
        System.out.println("Ex1b: 2 * 3 * 4 = " + multiply(2, 3, 4));
        System.out.println("Ex2: 2.5 * 4.0 = " + multiply(2.5, 4.0));

        printInfo("Kiran", 24);
        printInfo(24, "Kiran");

        System.out.printf("Ex4: Circle area = %.2f, Rect area = %.2f, Tri area = %.2f%n",
                area(5.0), area(4.0, 6.0), area(4.0, 6.0, true));

        byte b = 10;
        testPromotion(b); // byte promotes to int (nearest match)
        testPromotion(10.5f); // float promotes to double

        log("Single message"); // Calls exact match log(String)
        log("One", "Two", "Three"); // Calls varargs log(String...)
    }
}
