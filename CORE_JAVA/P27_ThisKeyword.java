package CORE_JAVA;

/**
 * 27. THIS KEYWORD IN JAVA (6 Examples: Easy to Hard)
 * 'this' is a reference variable that refers to the current object.
 */

// Example 1 (Easy): Resolving variable shadowing (instance vs parameter)
class Laptop {
    private String brand;
    private int ramGb;

    public Laptop(String brand, int ramGb) {
        this.brand = brand; // 'this.brand' = instance field, 'brand' = parameter
        this.ramGb = ramGb;
    }

    public void show() {
        System.out.println("Ex1: Laptop[brand=" + this.brand + ", ram=" + this.ramGb + "GB]");
    }
}

// Example 2 (Easy): Invoking current class method using this.method()
class Printer {
    public void printHeader() {
        System.out.println("Ex2: === Report Header ===");
    }

    public void printBody() {
        this.printHeader(); // Explicitly calling current object's method
        System.out.println("Ex2: Report Body Content");
    }
}

// Example 3 (Medium): Constructor Chaining using this(...)
class UserAccount {
    private String username;
    private String role;
    private boolean active;

    public UserAccount(String username) {
        this(username, "USER", true); // Calls 3-arg constructor (must be 1st statement)
    }

    public UserAccount(String username, String role, boolean active) {
        this.username = username;
        this.role = role;
        this.active = active;
    }

    public void display() {
        System.out.println("Ex3: User=" + username + ", Role=" + role + ", Active=" + active);
    }
}

// Example 4 (Medium): Returning 'this' for Method Chaining (Fluent API)
class QueryBuilder {
    private String table = "";
    private String condition = "";
    private int limit = 0;

    public QueryBuilder from(String table) {
        this.table = table;
        return this;
    }

    public QueryBuilder where(String condition) {
        this.condition = condition;
        return this;
    }

    public QueryBuilder limit(int limit) {
        this.limit = limit;
        return this;
    }

    public String build() {
        return "SELECT * FROM " + table
                + (condition.isEmpty() ? "" : " WHERE " + condition)
                + (limit > 0 ? " LIMIT " + limit : "");
    }
}

// Example 5 (Hard): Passing 'this' as an argument to another object/method
class OrderProcessor {
    public void process(Order order) {
        System.out.println("Ex5: Processing Order #" + order.getOrderId() + " for $" + order.getAmount());
    }
}

class Order {
    private int orderId;
    private double amount;

    public Order(int orderId, double amount) {
        this.orderId = orderId;
        this.amount = amount;
    }

    public int getOrderId() { return orderId; }
    public double getAmount() { return amount; }

    public void submit(OrderProcessor processor) {
        processor.process(this); // Passes current Order instance
    }
}

// Example 6 (Hard): Outer.this to resolve shadowing in an Inner Class
class Outer {
    private String name = "OuterScope";

    class Inner {
        private String name = "InnerScope";

        public void showScopes() {
            String name = "LocalScope";
            System.out.println("Ex6: local=" + name
                    + ", inner=" + this.name
                    + ", outer=" + Outer.this.name);
        }
    }
}

public class P27_ThisKeyword {

    public static void main(String[] args) {
        // Ex1
        Laptop laptop = new Laptop("Dell XPS", 16);
        laptop.show();

        // Ex2
        Printer printer = new Printer();
        printer.printBody();

        // Ex3
        UserAccount u1 = new UserAccount("aarav");
        UserAccount u2 = new UserAccount("admin_diya", "ADMIN", true);
        u1.display();
        u2.display();

        // Ex4
        String sql = new QueryBuilder()
                .from("students")
                .where("marks >= 80")
                .limit(10)
                .build();
        System.out.println("Ex4: " + sql);

        // Ex5
        Order order = new Order(501, 149.99);
        order.submit(new OrderProcessor());

        // Ex6
        Outer outer = new Outer();
        Outer.Inner inner = outer.new Inner();
        inner.showScopes();
    }
}
