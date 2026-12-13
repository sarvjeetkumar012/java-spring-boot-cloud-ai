package Advance_java;

/**
 * 7. ENUM AS A CLASS IN JAVA (5 Examples: Easy to Hard)
 * Enums are special classes extending java.lang.Enum with private constructors,
 * fields, instance methods, static lookup methods, and constant-specific behavior.
 */

// Ex1 (Easy): Enum with field, private constructor, and getter
enum HttpStatus {
    OK(200),
    NOT_FOUND(404),
    SERVER_ERROR(500);

    private final int code;

    HttpStatus(int code) { // Enum constructors are implicitly private
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}

// Ex2 (Easy): Enum with multiple fields & computed method
enum SolarPlanet {
    EARTH(5.97e24, 6.37e6),
    MARS(6.42e23, 3.39e6);

    private final double massKg;
    private final double radiusMeters;
    private static final double G = 6.67430e-11;

    SolarPlanet(double massKg, double radiusMeters) {
        this.massKg = massKg;
        this.radiusMeters = radiusMeters;
    }

    public double surfaceGravity() {
        return G * massKg / (radiusMeters * radiusMeters);
    }
}

// Ex3 (Medium): Static reverse-lookup method on an Enum class
enum CurrencyCode {
    USD("$"), INR("₹"), EUR("€");

    private final String symbol;

    CurrencyCode(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() { return symbol; }

    public static CurrencyCode fromSymbol(String sym) {
        for (CurrencyCode c : values()) {
            if (c.symbol.equals(sym)) return c;
        }
        throw new IllegalArgumentException("Unknown symbol: " + sym);
    }
}

// Ex4 (Hard): Constant-specific abstract method implementation
enum MathOp {
    ADD {
        @Override double apply(double a, double b) { return a + b; }
    },
    SUBTRACT {
        @Override double apply(double a, double b) { return a - b; }
    },
    MULTIPLY {
        @Override double apply(double a, double b) { return a * b; }
    },
    DIVIDE {
        @Override double apply(double a, double b) {
            if (b == 0) throw new ArithmeticException("Divide by zero");
            return a / b;
        }
    };

    abstract double apply(double a, double b);
}

// Ex5 (Hard): Thread-safe Enum Singleton Pattern (Recommended by Effective Java)
enum AppRegistry {
    INSTANCE;

    private String environment = "DEV";

    public String getEnvironment() { return environment; }
    public void setEnvironment(String environment) { this.environment = environment; }
}

public class P07_EnumClass {

    public static void main(String[] args) {
        // Ex1
        System.out.println("Ex1: " + HttpStatus.NOT_FOUND + " -> " + HttpStatus.NOT_FOUND.getCode());

        // Ex2
        System.out.printf("Ex2: Earth gravity = %.2f m/s^2, Mars gravity = %.2f m/s^2%n",
                SolarPlanet.EARTH.surfaceGravity(), SolarPlanet.MARS.surfaceGravity());

        // Ex3
        CurrencyCode found = CurrencyCode.fromSymbol("€");
        System.out.println("Ex3: Symbol '€' belongs to " + found);

        // Ex4
        System.out.println("Ex4: 12 * 4 = " + MathOp.MULTIPLY.apply(12, 4));
        System.out.println("Ex4: 12 / 4 = " + MathOp.DIVIDE.apply(12, 4));

        // Ex5
        AppRegistry.INSTANCE.setEnvironment("PROD");
        System.out.println("Ex5 (Enum Singleton): env = " + AppRegistry.INSTANCE.getEnvironment());
    }
}
