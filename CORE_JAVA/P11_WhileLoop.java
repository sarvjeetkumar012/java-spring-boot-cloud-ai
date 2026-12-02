package CORE_JAVA;

/**
 * 11. WHILE LOOP (6 Examples: Easy to Hard)
 */
public class P11_WhileLoop {

    public static void main(String[] args) {
        // Example 1 (Easy): Print numbers 1 to 5
        System.out.print("Ex1 (1 to 5): ");
        int i = 1;
        while (i <= 5) {
            System.out.print(i + " ");
            i++;
        }
        System.out.println();

        // Example 2 (Easy): Sum of first N natural numbers
        int n = 10, sum = 0, k = 1;
        while (k <= n) {
            sum += k;
            k++;
        }
        System.out.println("Ex2: Sum of 1..10 = " + sum);

        // Example 3 (Medium): Count digits in a number
        int num = 987654;
        int temp = num, digits = 0;
        while (temp > 0) {
            temp /= 10;
            digits++;
        }
        System.out.println("Ex3: Digits in " + num + " = " + digits);

        // Example 4 (Medium): Reverse a number
        int original = 12345;
        int rev = 0, copy = original;
        while (copy != 0) {
            int digit = copy % 10;
            rev = rev * 10 + digit;
            copy /= 10;
        }
        System.out.println("Ex4: Reverse of " + original + " = " + rev);

        // Example 5 (Hard): Palindrome number check
        int palNum = 12321;
        int pCopy = palNum, pRev = 0;
        while (pCopy > 0) {
            pRev = pRev * 10 + (pCopy % 10);
            pCopy /= 10;
        }
        System.out.println("Ex5: Is " + palNum + " palindrome? " + (palNum == pRev));

        // Example 6 (Hard): GCD (Greatest Common Divisor) using Euclidean Algorithm
        int a = 48, b = 18;
        int x = a, y = b;
        while (y != 0) {
            int rem = x % y;
            x = y;
            y = rem;
        }
        System.out.println("Ex6: GCD of " + a + " and " + b + " = " + x);
    }
}
