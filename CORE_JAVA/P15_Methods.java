package CORE_JAVA;

/**
 * 15. METHODS IN JAVA (6 Examples: Easy to Hard)
 */
public class P15_Methods {

    // Ex1 (Easy): Void method with no parameters
    static void greet() {
        System.out.println("Ex1: Welcome to Java Methods!");
    }

    // Ex2 (Easy): Method with parameters and return value
    static int add(int a, int b) {
        return a + b;
    }

    // Ex3 (Medium): Method returning boolean (Even check)
    static boolean isEven(int n) {
        return n % 2 == 0;
    }

    // Ex4 (Medium): Varargs method (variable number of arguments)
    static int sumAll(int... numbers) {
        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        return total;
    }

    // Ex5 (Hard): Method accepting and returning an array (Reverse array)
    static int[] reverseArray(int[] arr) {
        int[] rev = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            rev[i] = arr[arr.length - 1 - i];
        }
        return rev;
    }

    // Ex6 (Hard): Recursive method (Factorial & Fibonacci)
    static long factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        greet();
        System.out.println("Ex2: add(12, 8) = " + add(12, 8));
        System.out.println("Ex3: isEven(15) = " + isEven(15));
        System.out.println("Ex4: sumAll(10, 20, 30, 40) = " + sumAll(10, 20, 30, 40));

        int[] orig = {1, 2, 3, 4, 5};
        int[] reversed = reverseArray(orig);
        System.out.print("Ex5: Reversed array = ");
        for (int x : reversed) System.out.print(x + " ");
        System.out.println();

        System.out.println("Ex6: Recursive factorial(5) = " + factorial(5));
    }
}
