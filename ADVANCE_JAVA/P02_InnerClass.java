package ADVANCE_JAVA;

/**
 * 2. INNER CLASSES IN JAVA (5 Examples: Easy to Hard)
 * Covers: Member Inner Class, Private Access, Outer.this, Local Inner Class,
 * and Static Nested Class.
 */

// Ex1 (Easy) & Ex2 (Easy): Member Inner Class accessing Outer's private field
class University {
    private String name = "Tech University";

    class Department {
        private String deptName;

        Department(String deptName) {
            this.deptName = deptName;
        }

        void showInfo() {
            // Directly accesses private member 'name' of Outer class
            System.out.println("Ex1/Ex2: " + deptName + " Department at " + name);
        }
    }
}

// Ex3 (Medium): Resolving Shadowing using Outer.this
class OuterBox {
    private int value = 100;

    class InnerBox {
        private int value = 200;

        void printValues(int value) {
            System.out.println("Ex3: param=" + value
                    + ", inner=" + this.value
                    + ", outer=" + OuterBox.this.value);
        }
    }
}

// Ex4 (Medium): Local Inner Class (defined inside a method)
class BillingService {
    void generateBill(double amount) {
        final double taxRate = 0.18; // Effectively final

        class TaxCalculator {
            double totalWithTax() {
                return amount + (amount * taxRate);
            }
        }

        TaxCalculator calc = new TaxCalculator();
        System.out.println("Ex4 (Local Inner Class): Total = $" + calc.totalWithTax());
    }
}

// Ex5 (Hard): Static Nested Class vs Member Inner Class (Builder Pattern)
class HttpRequest {
    private final String url;
    private final String method;

    private HttpRequest(Builder builder) {
        this.url = builder.url;
        this.method = builder.method;
    }

    // Static Nested Class: instantiated without an HttpRequest object
    static class Builder {
        private String url;
        private String method = "GET";

        Builder url(String url) {
            this.url = url;
            return this;
        }

        Builder method(String method) {
            this.method = method;
            return this;
        }

        HttpRequest build() {
            return new HttpRequest(this);
        }
    }

    void send() {
        System.out.println("Ex5 (Static Nested Builder): " + method + " -> " + url);
    }
}

public class P02_InnerClass {

    public static void main(String[] args) {
        // Ex1 & Ex2: Member Inner Class requires an Outer instance
        University uni = new University();
        University.Department cs = uni.new Department("Computer Science");
        cs.showInfo();

        // Ex3: Outer.this
        OuterBox outer = new OuterBox();
        OuterBox.InnerBox inner = outer.new InnerBox();
        inner.printValues(300);

        // Ex4: Local Inner Class
        new BillingService().generateBill(500.0);

        // Ex5: Static Nested Class Builder
        HttpRequest req = new HttpRequest.Builder()
                .url("https://api.example.com/users")
                .method("POST")
                .build();
        req.send();
    }
}
