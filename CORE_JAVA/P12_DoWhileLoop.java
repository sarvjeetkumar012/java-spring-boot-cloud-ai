package CORE_JAVA;

/**
 * 12. DO-WHILE LOOP (6 Examples: Easy to Hard)
 * Guarantees execution at least once before checking the condition.
 */
public class P12_DoWhileLoop {

    public static void main(String[] args) {
        // Example 1 (Easy): Print 1 to 5
        System.out.print("Ex1 (1 to 5): ");
        int i = 1;
        do {
            System.out.print(i + " ");
            i++;
        } while (i <= 5);
        System.out.println();

        // Example 2 (Easy): Condition is false initially, still runs once
        int x = 100;
        do {
            System.out.println("Ex2: Executed once even though x=" + x + " is not < 10");
        } while (x < 10);

        // Example 3 (Medium): Countdown timer from 5 to 1
        System.out.print("Ex3 (Countdown): ");
        int count = 5;
        do {
            System.out.print(count + "... ");
            count--;
        } while (count > 0);
        System.out.println("Go!");

        // Example 4 (Medium): Sum of digits of a number
        int num = 4567;
        int temp = num, digitSum = 0;
        do {
            digitSum += temp % 10;
            temp /= 10;
        } while (temp > 0);
        System.out.println("Ex4: Sum of digits of " + num + " = " + digitSum);

        // Example 5 (Hard): Simulated Menu-Driven ATM Loop
        int[] simulatedChoices = {1, 2, 4}; // 1=Check Balance, 2=Deposit, 4=Exit
        int idx = 0;
        double balance = 1000.0;
        int choice;
        System.out.println("Ex5: Simulated ATM Menu:");
        do {
            choice = simulatedChoices[idx++];
            switch (choice) {
                case 1 -> System.out.println("  -> Balance: $" + balance);
                case 2 -> {
                    balance += 500;
                    System.out.println("  -> Deposited $500. New Balance: $" + balance);
                }
                case 4 -> System.out.println("  -> Exiting ATM.");
                default -> System.out.println("  -> Invalid choice.");
            }
        } while (choice != 4 && idx < simulatedChoices.length);

        // Example 6 (Hard): Digital Root (keep summing digits until single digit remains)
        int val = 9875;
        int current = val;
        do {
            int sum = 0;
            int n = current;
            while (n > 0) {
                sum += n % 10;
                n /= 10;
            }
            current = sum;
        } while (current >= 10);
        System.out.println("Ex6: Digital Root of " + val + " = " + current);
    }
}
