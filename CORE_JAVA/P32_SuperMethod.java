package CORE_JAVA;

/**
 * 32. super() CONSTRUCTOR & super.method() CALL (6 Examples: Easy to Hard)
 * - super(...) calls the PARENT class constructor (must be the 1st statement).
 * - super.method() calls the PARENT class's version of an overridden method.
 */

// Ex1 (Easy): Implicit super() call to parent's no-arg constructor
class BaseUnit {
    BaseUnit() {
        System.out.println("Ex1: BaseUnit() constructor called");
    }
}

class ChildUnit extends BaseUnit {
    ChildUnit() {
        // Compiler automatically inserts super(); here
        System.out.println("Ex1: ChildUnit() constructor called");
    }
}

// Ex2 (Easy): Explicit super(args) when parent has no default constructor
class CloudServer {
    String region;

    CloudServer(String region) {
        this.region = region;
    }
}

class ApiServer extends CloudServer {
    int port;

    ApiServer(String region, int port) {
        super(region); // Required because CloudServer has no 0-arg constructor
        this.port = port;
    }

    void show() {
        System.out.println("Ex2: ApiServer running in " + region + " on port " + port);
    }
}

// Ex3 (Medium): Calling overridden parent method using super.method()
class Notification {
    void send(String msg) {
        System.out.println("Ex3: [Log] Sending -> " + msg);
    }
}

class EmailNotification extends Notification {
    @Override
    void send(String msg) {
        super.send(msg); // Reuse parent logging behavior
        System.out.println("Ex3: [Email] Delivered -> " + msg);
    }
}

// Ex4 (Medium): Multi-level super() constructor chain (3 levels)
class LevelOne {
    LevelOne(String tag) {
        System.out.println("Ex4 [1]: LevelOne -> " + tag);
    }
}

class LevelTwo extends LevelOne {
    LevelTwo(String tag) {
        super(tag);
        System.out.println("Ex4 [2]: LevelTwo initialized");
    }
}

class LevelThree extends LevelTwo {
    LevelThree(String tag) {
        super(tag);
        System.out.println("Ex4 [3]: LevelThree ready");
    }
}

// Ex5 (Hard): Combining this() and super() in the same class hierarchy
class AccountBase {
    String owner;

    AccountBase(String owner) {
        this.owner = owner;
    }
}

class SavingsAccount extends AccountBase {
    double rate;

    SavingsAccount(String owner) {
        this(owner, 4.5); // Calls sibling constructor (which calls super)
    }

    SavingsAccount(String owner, double rate) {
        super(owner); // Calls parent AccountBase(String)
        this.rate = rate;
    }

    void details() {
        System.out.println("Ex5: SavingsAccount[owner=" + owner + ", rate=" + rate + "%]");
    }
}

// Ex6 (Hard): Template-style extension using super.method() for price calculation
class BaseOrder {
    double subtotal;

    BaseOrder(double subtotal) {
        this.subtotal = subtotal;
    }

    double calculateTotal() {
        return subtotal;
    }
}

class TaxedOrder extends BaseOrder {
    double taxRate;

    TaxedOrder(double subtotal, double taxRate) {
        super(subtotal);
        this.taxRate = taxRate;
    }

    @Override
    double calculateTotal() {
        double base = super.calculateTotal(); // Delegates base calculation to parent
        return base + (base * taxRate);
    }
}

public class P32_SuperMethod {

    public static void main(String[] args) {
        // Ex1
        new ChildUnit();

        // Ex2
        new ApiServer("ap-south-1", 8080).show();

        // Ex3
        new EmailNotification().send("Welcome aboard!");

        // Ex4
        new LevelThree("TRACE-101");

        // Ex5
        new SavingsAccount("Diya").details();

        // Ex6
        TaxedOrder order = new TaxedOrder(1000.0, 0.18);
        System.out.println("Ex6: Total with 18% tax = $" + order.calculateTotal());
    }
}
