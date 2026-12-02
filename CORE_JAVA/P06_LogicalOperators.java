package CORE_JAVA;

/**
 * 6. LOGICAL OPERATORS IN JAVA
 * Demonstrates && (AND), || (OR), ! (NOT), and short-circuiting behavior.
 */
public class P06_LogicalOperators {

    public static void main(String[] args) {
        int age = 22;
        boolean hasLicense = true;
        boolean hasFine = false;

        // 1. Logical AND (&&) - true only if BOTH conditions are true
        boolean canDrive = (age >= 18) && hasLicense;
        System.out.println("Can drive (age >= 18 && hasLicense): " + canDrive);

        // 2. Logical OR (||) - true if AT LEAST ONE condition is true
        boolean needsReview = (age < 18) || hasFine;
        System.out.println("Needs review (age < 18 || hasFine): " + needsReview);

        // 3. Logical NOT (!) - reverses boolean value
        System.out.println("!hasFine (no fine): " + (!hasFine));

        // 4. Combining multiple logical operators
        boolean isWeekend = true;
        boolean isHoliday = false;
        boolean hasWork = false;
        boolean canRelax = (isWeekend || isHoliday) && !hasWork;
        System.out.println("Can relax: " + canRelax);

        // 5. Short-Circuiting Demonstration
        int count = 5;
        // Since (count < 0) is false, right side (++count > 0) is NOT evaluated
        boolean result = (count < 0) && (++count > 0);
        System.out.println("\nShort-circuit && result: " + result + ", count remained: " + count);

        // Since (count > 0) is true, right side (++count > 0) is NOT evaluated
        boolean resultOr = (count > 0) || (++count > 0);
        System.out.println("Short-circuit || result: " + resultOr + ", count remained: " + count);
    }
}
