package CORE_JAVA;

/**
 * 8. IF-ELSE-IF LADDER (6 Examples: Easy to Hard)
 */
public class P08_IfElseIf {

    public static void main(String[] args) {
        // Example 1 (Easy): Number sign check (Positive, Negative, Zero)
        int n = 0;
        if (n > 0) {
            System.out.println("Ex1: Positive");
        } else if (n < 0) {
            System.out.println("Ex1: Negative");
        } else {
            System.out.println("Ex1: Zero");
        }

        // Example 2 (Easy): Student Grade Calculator
        int marks = 84;
        if (marks >= 90) {
            System.out.println("Ex2: Grade A+");
        } else if (marks >= 80) {
            System.out.println("Ex2: Grade A");
        } else if (marks >= 70) {
            System.out.println("Ex2: Grade B");
        } else if (marks >= 50) {
            System.out.println("Ex2: Grade C");
        } else {
            System.out.println("Ex2: Fail");
        }

        // Example 3 (Medium): Largest of three numbers
        int x = 25, y = 40, z = 32;
        if (x >= y && x >= z) {
            System.out.println("Ex3: Largest is " + x);
        } else if (y >= x && y >= z) {
            System.out.println("Ex3: Largest is " + y);
        } else {
            System.out.println("Ex3: Largest is " + z);
        }

        // Example 4 (Medium): Character Type Classifier
        char ch = '7';
        if (ch >= 'A' && ch <= 'Z') {
            System.out.println("Ex4: Uppercase Letter");
        } else if (ch >= 'a' && ch <= 'z') {
            System.out.println("Ex4: Lowercase Letter");
        } else if (ch >= '0' && ch <= '9') {
            System.out.println("Ex4: Digit");
        } else {
            System.out.println("Ex4: Special Character");
        }

        // Example 5 (Hard): Electricity Bill Slab Calculator
        int units = 280;
        double bill;
        if (units <= 100) {
            bill = units * 1.5;
        } else if (units <= 200) {
            bill = (100 * 1.5) + ((units - 100) * 2.5);
        } else if (units <= 300) {
            bill = (100 * 1.5) + (100 * 2.5) + ((units - 200) * 4.0);
        } else {
            bill = (100 * 1.5) + (100 * 2.5) + (100 * 4.0) + ((units - 300) * 6.0);
        }
        System.out.println("Ex5: Electricity Bill for " + units + " units = $" + bill);

        // Example 6 (Hard): Triangle Type Classifier (Equilateral, Isosceles, Scalene, Invalid)
        int s1 = 5, s2 = 5, s3 = 8;
        if (s1 + s2 <= s3 || s1 + s3 <= s2 || s2 + s3 <= s1) {
            System.out.println("Ex6: Invalid Triangle");
        } else if (s1 == s2 && s2 == s3) {
            System.out.println("Ex6: Equilateral Triangle");
        } else if (s1 == s2 || s2 == s3 || s1 == s3) {
            System.out.println("Ex6: Isosceles Triangle");
        } else {
            System.out.println("Ex6: Scalene Triangle");
        }
    }
}
