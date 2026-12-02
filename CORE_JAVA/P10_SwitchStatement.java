package CORE_JAVA;

/**
 * 10. SWITCH STATEMENT (6 Examples: Easy to Hard)
 * Includes classic switch and modern Java 14+ switch expressions.
 */
public class P10_SwitchStatement {

    public static void main(String[] args) {
        // Example 1 (Easy): Day of the week (classic switch)
        int day = 3;
        switch (day) {
            case 1: System.out.println("Ex1: Monday"); break;
            case 2: System.out.println("Ex1: Tuesday"); break;
            case 3: System.out.println("Ex1: Wednesday"); break;
            case 4: System.out.println("Ex1: Thursday"); break;
            case 5: System.out.println("Ex1: Friday"); break;
            default: System.out.println("Ex1: Weekend");
        }

        // Example 2 (Easy): Vowel or Consonant using grouped cases
        char ch = 'e';
        switch (Character.toLowerCase(ch)) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println("Ex2: '" + ch + "' is a Vowel");
                break;
            default:
                System.out.println("Ex2: '" + ch + "' is a Consonant");
        }

        // Example 3 (Medium): Simple Calculator using char operator
        double n1 = 20, n2 = 4;
        char op = '/';
        switch (op) {
            case '+' -> System.out.println("Ex3: Sum = " + (n1 + n2));
            case '-' -> System.out.println("Ex3: Diff = " + (n1 - n2));
            case '*' -> System.out.println("Ex3: Prod = " + (n1 * n2));
            case '/' -> System.out.println("Ex3: Div = " + (n2 != 0 ? (n1 / n2) : "Cannot divide by zero"));
            default -> System.out.println("Ex3: Invalid Operator");
        }

        // Example 4 (Medium): Switch Expression returning a value (Season Finder)
        int month = 11;
        String season = switch (month) {
            case 12, 1, 2 -> "Winter";
            case 3, 4, 5 -> "Spring";
            case 6, 7, 8 -> "Summer";
            case 9, 10, 11 -> "Autumn";
            default -> "Invalid Month";
        };
        System.out.println("Ex4: Month " + month + " is in " + season);

        // Example 5 (Hard): Days in a month (including leap year logic with yield)
        int targetMonth = 2;
        int year = 2024;
        int days = switch (targetMonth) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> {
                boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
                yield isLeap ? 29 : 28;
            }
            default -> -1;
        };
        System.out.println("Ex5: Days in month " + targetMonth + " of " + year + " = " + days);

        // Example 6 (Hard): Role-based HTTP Access Control using String switch
        String role = "ADMIN";
        String method = "DELETE";
        String access = switch (role) {
            case "ADMIN" -> "Full Access Granted for " + method;
            case "EDITOR" -> switch (method) {
                case "GET", "POST", "PUT" -> "Access Granted for " + method;
                default -> "Access Denied for " + method;
            };
            case "VIEWER" -> method.equals("GET") ? "Read-Only Access Granted" : "Access Denied";
            default -> "Unknown Role";
        };
        System.out.println("Ex6: " + access);
    }
}
