package CORE_JAVA;

/**
 * 9. TERNARY OPERATOR (6 Examples: Easy to Hard)
 * Syntax: condition ? expressionIfTrue : expressionIfFalse
 */
public class P09_TernaryOperator {

    public static void main(String[] args) {
        // Example 1 (Easy): Even or Odd
        int num = 17;
        String parity = (num % 2 == 0) ? "Even" : "Odd";
        System.out.println("Ex1: " + num + " is " + parity);

        // Example 2 (Easy): Minimum of two numbers
        int a = 14, b = 9;
        int min = (a < b) ? a : b;
        System.out.println("Ex2: Minimum is " + min);

        // Example 3 (Medium): Absolute value without Math.abs()
        int val = -35;
        int absVal = (val < 0) ? -val : val;
        System.out.println("Ex3: Absolute value of " + val + " is " + absVal);

        // Example 4 (Medium): Pass/Fail with distinction check (nested ternary)
        int score = 88;
        String result = (score >= 75) ? "Distinction" : (score >= 40) ? "Pass" : "Fail";
        System.out.println("Ex4: Result = " + result);

        // Example 5 (Hard): Largest of three numbers using nested ternary
        int x = 19, y = 42, z = 27;
        int maxOfThree = (x > y) ? ((x > z) ? x : z) : ((y > z) ? y : z);
        System.out.println("Ex5: Max of (" + x + ", " + y + ", " + z + ") = " + maxOfThree);

        // Example 6 (Hard): Dynamic Discount Calculation based on membership and cart value
        boolean isMember = true;
        double cartTotal = 1200.0;
        double discountRate = isMember ? (cartTotal >= 1000 ? 0.20 : 0.10) : (cartTotal >= 1000 ? 0.05 : 0.0);
        double finalAmount = cartTotal * (1 - discountRate);
        System.out.println("Ex6: Discount = " + (discountRate * 100) + "%, Final Amount = $" + finalAmount);
    }
}
