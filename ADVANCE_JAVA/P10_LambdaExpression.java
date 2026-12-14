package Advance_java;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

/**
 * 10. LAMBDA EXPRESSIONS IN JAVA (5 Examples: Easy to Hard)
 * Syntax: (parameters) -> expression  OR  (parameters) -> { statements; }
 * Works with Functional Interfaces (interfaces with a single abstract method).
 */

@FunctionalInterface
interface Sayable {
    void say();
}

@FunctionalInterface
interface MathOperation {
    int operate(int a, int b);
}

@FunctionalInterface
interface FactorialCalc {
    long compute(int n);
}

public class P10_LambdaExpression {

    public static void main(String[] args) {
        // Ex1 (Easy): Zero-parameter Lambda
        Sayable greet = () -> System.out.println("Ex1: Hello from Lambda Expression!");
        greet.say();

        // Ex2 (Easy): Multi-parameter Lambda with implicit return
        MathOperation add = (a, b) -> a + b;
        MathOperation multiply = (a, b) -> a * b;
        System.out.println("Ex2: 10 + 5 = " + add.operate(10, 5)
                + ", 10 * 5 = " + multiply.operate(10, 5));

        // Ex3 (Medium): Multi-line Block Lambda (requires braces and explicit return)
        FactorialCalc factorial = n -> {
            long result = 1;
            for (int i = 2; i <= n; i++) {
                result *= i;
            }
            return result;
        };
        System.out.println("Ex3: Factorial(6) = " + factorial.compute(6));

        // Ex4 (Medium): Lambda with List.sort() and forEach()
        List<String> languages = Arrays.asList("Python", "Java", "Go", "JavaScript");
        languages.sort((s1, s2) -> Integer.compare(s1.length(), s2.length()));
        System.out.print("Ex4 (Sorted by length): ");
        languages.forEach(lang -> System.out.print(lang + " "));
        System.out.println();

        // Ex5 (Hard): Combining Predicate + Stream API with Lambdas
        List<Integer> numbers = List.of(12, 5, 28, 7, 40, 15, 3);
        Predicate<Integer> isEven = n -> n % 2 == 0;
        Predicate<Integer> greaterThanTen = n -> n > 10;

        List<Integer> processed = numbers.stream()
                .filter(isEven.and(greaterThanTen))
                .map(n -> n * 10)
                .toList();
        System.out.println("Ex5 (Even & >10, multiplied by 10): " + processed);
    }
}
