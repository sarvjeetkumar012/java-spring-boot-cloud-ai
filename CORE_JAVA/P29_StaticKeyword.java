package CORE_JAVA;

import static java.lang.Math.PI;
import static java.lang.Math.pow;

/**
 * 29. STATIC KEYWORD IN JAVA (6 Examples: Easy to Hard)
 * Covers: Static Variable, Static Method, Static Block, Execution Order,
 * Static Nested Class, Static Import, and Static Factory Method.
 */

// Ex1 (Easy): Static Variable (shared across all objects)
class Counter {
    static int totalObjects = 0; // Shared by all Counter instances
    int instanceId;

    Counter() {
        totalObjects++;
        instanceId = totalObjects;
    }

    void show() {
        System.out.println("Ex1 (Static Variable): instanceId=" + instanceId + ", totalObjects=" + totalObjects);
    }
}

// Ex2 (Easy): Static Method (called using ClassName.method() without an object)
class MathUtils {
    static int square(int n) {
        return n * n;
    }

    static double circleArea(double radius) {
        // Uses static imports PI and pow
        return PI * pow(radius, 2);
    }
}

// Ex3 (Medium): Static Block (runs ONCE when the class is first loaded)
class AppConfig {
    static String env;
    static int maxConnections;

    static {
        System.out.println("Ex3: Static block executing (class loaded)...");
        env = "PRODUCTION";
        maxConnections = 50;
    }
}

// Ex4 (Medium): Execution Order (Static Block -> Instance Block -> Constructor)
class LifecycleDemo {
    static {
        System.out.println("Ex4 [1]: Static Block (runs once per class)");
    }

    {
        System.out.println("Ex4 [2]: Instance Initializer Block (runs before every constructor)");
    }

    LifecycleDemo() {
        System.out.println("Ex4 [3]: Constructor");
    }
}

// Ex5 (Hard): Static Nested Class (can be instantiated without an Outer object)
class OuterSystem {
    private static String systemName = "CoreEngine";
    private String instanceNote = "Non-static field";

    static class Logger {
        void log(String message) {
            // Can access static members of OuterSystem directly, NOT non-static instanceNote
            System.out.println("Ex5 (Static Nested Class) [" + systemName + "]: " + message);
        }
    }
}

// Ex6 (Hard): Static Factory Method Pattern (alternative to public constructors)
class Temperature {
    private final double celsius;

    private Temperature(double celsius) {
        this.celsius = celsius;
    }

    public static Temperature fromCelsius(double c) {
        return new Temperature(c);
    }

    public static Temperature fromFahrenheit(double f) {
        return new Temperature((f - 32) * 5.0 / 9.0);
    }

    public double getCelsius() {
        return celsius;
    }
}

public class P29_StaticKeyword {

    public static void main(String[] args) {
        // Ex1: Static variable
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();
        c1.show();
        c3.show();

        // Ex2: Static method & static import
        System.out.println("Ex2 (Static Method): square(6) = " + MathUtils.square(6));
        System.out.printf("Ex2 (Static Import): circleArea(3) = %.2f%n", MathUtils.circleArea(3));

        // Ex3: Static block
        System.out.println("Ex3: env=" + AppConfig.env + ", maxConn=" + AppConfig.maxConnections);

        // Ex4: Execution order across 2 objects
        System.out.println("\n--- Ex4: Creating 1st LifecycleDemo ---");
        new LifecycleDemo();
        System.out.println("--- Ex4: Creating 2nd LifecycleDemo ---");
        new LifecycleDemo();

        // Ex5: Static nested class
        OuterSystem.Logger logger = new OuterSystem.Logger();
        logger.log("System initialized successfully.");

        // Ex6: Static factory methods
        Temperature t1 = Temperature.fromCelsius(25.0);
        Temperature t2 = Temperature.fromFahrenheit(98.6);
        System.out.printf("Ex6 (Static Factory): t1=%.1fC, t2=%.1fC%n", t1.getCelsius(), t2.getCelsius());
    }
}
