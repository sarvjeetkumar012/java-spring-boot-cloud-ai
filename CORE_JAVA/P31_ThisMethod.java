package CORE_JAVA;

/**
 * 31. this() CONSTRUCTOR & METHOD CALL (6 Examples: Easy to Hard)
 * - this(...) calls another constructor in the SAME class (must be the 1st statement).
 * - this.method() calls an instance method on the current object.
 */

// Ex1 (Easy): Basic this() calling a parameterized constructor with defaults
class DemoBox {
    int width, height;

    DemoBox() {
        this(10, 10); // Calls 2-arg constructor
    }

    DemoBox(int width, int height) {
        this.width = width;
        this.height = height;
    }

    void show() {
        System.out.println("Ex1: DemoBox(" + width + " x " + height + ")");
    }
}

// Ex2 (Easy): Calling current class method with this.method()
class MessageHelper {
    void greet() {
        System.out.println("Ex2: Hello from MessageHelper!");
    }

    void start() {
        this.greet(); // Calls greet() on current instance
    }
}

// Ex3 (Medium): Multi-step Constructor Chaining (0 -> 1 -> 2 -> 3 args)
class CourseTicket {
    String course;
    String tier;
    double price;

    CourseTicket() {
        this("Core Java"); // -> 1-arg
    }

    CourseTicket(String course) {
        this(course, "Standard"); // -> 2-arg
    }

    CourseTicket(String course, String tier) {
        this(course, tier, 49.99); // -> 3-arg
    }

    CourseTicket(String course, String tier, double price) {
        this.course = course;
        this.tier = tier;
        this.price = price;
    }

    void printTicket() {
        System.out.println("Ex3: " + course + " [" + tier + "] = $" + price);
    }
}

// Ex4 (Medium): Validating in ONE master constructor via this()
class BankCard {
    String holder;
    double limit;

    BankCard(String holder) {
        this(holder, 5000.0);
    }

    BankCard(String holder, double limit) {
        if (limit < 1000) {
            throw new IllegalArgumentException("Minimum limit is 1000");
        }
        this.holder = holder;
        this.limit = limit;
    }

    void info() {
        System.out.println("Ex4: Card Holder=" + holder + ", Limit=$" + limit);
    }
}

// Ex5 (Hard): Combining this() constructor chaining with this.method() initialization
class ReportTask {
    String title;
    int priority;

    ReportTask(String title) {
        this(title, 1);
        this.logReady(); // Runs after chained constructor completes
    }

    ReportTask(String title, int priority) {
        this.title = title;
        this.priority = priority;
    }

    void logReady() {
        System.out.println("Ex5: Task '" + title + "' ready (priority=" + priority + ")");
    }
}

// Ex6 (Hard): Fluent method chaining using this.method() + return this
class PipelineStep {
    private String steps = "";

    public PipelineStep step(String name) {
        this.steps += (this.steps.isEmpty() ? "" : " -> ") + name;
        return this;
    }

    public void execute() {
        this.printPlan();
    }

    private void printPlan() {
        System.out.println("Ex6: Pipeline: " + this.steps);
    }
}

public class P31_ThisMethod {

    public static void main(String[] args) {
        // Ex1
        DemoBox b1 = new DemoBox();
        DemoBox b2 = new DemoBox(25, 40);
        b1.show();
        b2.show();

        // Ex2
        new MessageHelper().start();

        // Ex3
        new CourseTicket().printTicket();
        new CourseTicket("Spring Boot", "Pro", 99.0).printTicket();

        // Ex4
        new BankCard("Aarav").info();

        // Ex5
        new ReportTask("Monthly Audit");

        // Ex6
        new PipelineStep()
                .step("Fetch")
                .step("Validate")
                .step("Save")
                .execute();
    }
}
