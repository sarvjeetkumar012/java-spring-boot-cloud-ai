package CORE_JAVA;

/**
 * 1. VARIABLES IN JAVA
 * Demonstrates all variable types: Local, Instance, Static, and Final (Constant).
 */
public class P01_Variables {

    // 1. Instance Variable (belongs to an object, declared inside class, outside methods)
    String studentName = "Aarav";
    int rollNumber = 101;

    // 2. Static (Class) Variable (shared across all objects of the class)
    static String collegeName = "ABC Engineering College";

    // 3. Final Variable (Constant - value cannot be changed once assigned)
    final double PI = 3.14159;
    static final int MAX_MARKS = 100;

    public void showVariables() {
        // 4. Local Variable (declared inside a method/block, must be initialized before use)
        int localMarks = 92;
        String grade = "A+";

        System.out.println("--- Inside showVariables() ---");
        System.out.println("Local Variable (localMarks): " + localMarks);
        System.out.println("Local Variable (grade): " + grade);
        System.out.println("Instance Variable (studentName): " + studentName);
        System.out.println("Instance Variable (rollNumber): " + rollNumber);
        System.out.println("Static Variable (collegeName): " + collegeName);
        System.out.println("Final Variable (PI): " + PI);
        System.out.println("Static Final Constant (MAX_MARKS): " + MAX_MARKS);
    }

    public static void main(String[] args) {
        // Local variables in main
        int a = 10, b = 20;
        int sum = a + b;
        System.out.println("Local sum in main: " + sum);

        // Creating two objects to show instance vs static behavior
        P01_Variables obj1 = new P01_Variables();
        P01_Variables obj2 = new P01_Variables();

        obj2.studentName = "Diya";
        obj2.rollNumber = 102;

        // Changing static variable affects all objects
        P01_Variables.collegeName = "XYZ Tech University";

        System.out.println("\nObject 1:");
        obj1.showVariables();

        System.out.println("\nObject 2:");
        obj2.showVariables();
    }
}
