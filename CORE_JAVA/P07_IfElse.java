package CORE_JAVA;

/**
 * 7. IF-ELSE STATEMENT (6 Examples: Easy to Hard)
 */
public class P07_IfElse {

    public static void main(String[] args) {
        // Example 1 (Easy): Check positive or negative
        int num = -5;
        if (num >= 0) {
            System.out.println("Ex1: " + num + " is Non-negative");
        } else {
            System.out.println("Ex1: " + num + " is Negative");
        }

        // Example 2 (Easy): Even or Odd
        int value = 18;
        if (value % 2 == 0) {
            System.out.println("Ex2: " + value + " is Even");
        } else {
            System.out.println("Ex2: " + value + " is Odd");
        }

        // Example 3 (Medium): Voting eligibility with citizenship check
        int age = 20;
        boolean isCitizen = true;
        if (age >= 18 && isCitizen) {
            System.out.println("Ex3: Eligible to vote");
        } else {
            System.out.println("Ex3: Not eligible to vote");
        }

        // Example 4 (Medium): Largest of two numbers & difference
        int a = 45, b = 72;
        if (a > b) {
            System.out.println("Ex4: " + a + " is larger by " + (a - b));
        } else {
            System.out.println("Ex4: " + b + " is larger by " + (b - a));
        }

        // Example 5 (Hard): Leap Year Check
        int year = 2024;
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println("Ex5: " + year + " is a Leap Year");
        } else {
            System.out.println("Ex5: " + year + " is NOT a Leap Year");
        }

        // Example 6 (Hard): Nested if-else for Bank Loan Approval
        int creditScore = 740;
        double income = 55000;
        boolean hasExistingLoan = false;

        if (creditScore >= 700) {
            if (income >= 40000 && !hasExistingLoan) {
                System.out.println("Ex6: Loan Approved at Low Interest!");
            } else {
                System.out.println("Ex6: Loan Approved with Standard Verification.");
            }
        } else {
            System.out.println("Ex6: Loan Rejected due to low credit score.");
        }
    }
}
