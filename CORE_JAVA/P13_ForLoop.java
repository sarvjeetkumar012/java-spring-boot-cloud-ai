package CORE_JAVA;

/**
 * 13. FOR LOOP (6 Examples: Easy to Hard)
 */
public class P13_ForLoop {

    public static void main(String[] args) {
        // Example 1 (Easy): Multiplication table of 5
        System.out.print("Ex1 (5x Table): ");
        for (int i = 1; i <= 5; i++) {
            System.out.print((5 * i) + " ");
        }
        System.out.println();

        // Example 2 (Easy): Factorial of 6
        int fact = 1;
        for (int i = 1; i <= 6; i++) {
            fact *= i;
        }
        System.out.println("Ex2: Factorial of 6 = " + fact);

        // Example 3 (Medium): Fibonacci series (first 8 terms)
        System.out.print("Ex3 (Fibonacci): ");
        int a = 0, b = 1;
        for (int i = 1; i <= 8; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();

        // Example 4 (Medium): Prime number check
        int num = 29;
        boolean isPrime = num > 1;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                isPrime = false;
                break;
            }
        }
        System.out.println("Ex4: Is " + num + " prime? " + isPrime);

        // Example 5 (Hard): Right-angled Triangle Star Pattern (Nested for loop)
        System.out.println("Ex5 (Star Pattern):");
        for (int row = 1; row <= 4; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Example 6 (Hard): Armstrong numbers between 100 and 500
        System.out.print("Ex6 (Armstrong 100-500): ");
        for (int n = 100; n <= 500; n++) {
            int temp = n, sum = 0;
            while (temp > 0) {
                int d = temp % 10;
                sum += d * d * d;
                temp /= 10;
            }
            if (sum == n) {
                System.out.print(n + " ");
            }
        }
        System.out.println();
    }
}
