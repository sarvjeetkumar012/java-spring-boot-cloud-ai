package CORE_JAVA;

/**
 * 28. ALL CONSTRUCTORS IN JAVA (Easy to Hard)
 * Covers: Default, No-Arg, Parameterized, Overloaded, Copy, Private (Singleton),
 * and Constructor Chaining (this() & super()).
 */

// 1. Default Constructor (compiler automatically generates Bike() if none is defined)
class Bike {
    String model;
    int cc;

    void show() {
        System.out.println("Ex1 (Default Constructor): model=" + model + ", cc=" + cc);
    }
}

// 2. No-Arg & 3. Parameterized & 4. Overloaded Constructors
class Smartphone {
    private String brand;
    private int storageGb;
    private double price;

    // 2. No-Arg Constructor
    public Smartphone() {
        this.brand = "Generic";
        this.storageGb = 64;
        this.price = 199.99;
    }

    // 3. Parameterized Constructor (2 args)
    public Smartphone(String brand, int storageGb) {
        this.brand = brand;
        this.storageGb = storageGb;
        this.price = 499.99;
    }

    // 4. Overloaded Constructor (3 args)
    public Smartphone(String brand, int storageGb, double price) {
        this.brand = brand;
        this.storageGb = storageGb;
        this.price = price;
    }

    public void display(String label) {
        System.out.println(label + ": " + brand + " (" + storageGb + "GB) - $" + price);
    }
}

// 5. Copy Constructor (Deep copy for mutable array field)
class Course {
    private String name;
    private int[] scores;

    public Course(String name, int[] scores) {
        this.name = name;
        this.scores = scores.clone();
    }

    // Copy Constructor
    public Course(Course other) {
        this.name = other.name;
        this.scores = other.scores.clone(); // Deep copy so changes don't leak
    }

    public void setFirstScore(int val) {
        this.scores[0] = val;
    }

    public void show(String label) {
        System.out.println(label + ": " + name + ", firstScore=" + scores[0]);
    }
}

// 6. Private Constructor (Singleton Pattern - only 1 instance allowed)
class AppDatabase {
    private static AppDatabase instance;
    private String dbName;

    private AppDatabase() {
        this.dbName = "CoreJava_DB";
    }

    public static AppDatabase getInstance() {
        if (instance == null) {
            instance = new AppDatabase();
        }
        return instance;
    }

    public String getDbName() {
        return dbName;
    }
}

// 7. Constructor Chaining with super(...) and this(...)
class Vehicle {
    String type;

    Vehicle(String type) {
        this.type = type;
        System.out.println("Ex7a: Vehicle(String) constructor called -> " + type);
    }
}

class ElectricCar extends Vehicle {
    String model;
    int batteryKwh;

    // Chains to 2-arg constructor in same class
    ElectricCar(String model) {
        this(model, 75);
    }

    // Chains to parent class constructor via super(...)
    ElectricCar(String model, int batteryKwh) {
        super("Electric");
        this.model = model;
        this.batteryKwh = batteryKwh;
        System.out.println("Ex7b: ElectricCar(String, int) -> " + model + ", " + batteryKwh + " kWh");
    }
}

public class P28_Constructors {

    public static void main(String[] args) {
        // 1. Default constructor
        Bike b = new Bike();
        b.show();

        // 2, 3, 4. No-Arg, Parameterized, and Overloaded constructors
        Smartphone s1 = new Smartphone();
        Smartphone s2 = new Smartphone("Pixel", 128);
        Smartphone s3 = new Smartphone("Galaxy S25", 256, 899.99);
        s1.display("Ex2 (No-Arg)");
        s2.display("Ex3 (Parameterized)");
        s3.display("Ex4 (Overloaded)");

        // 5. Copy constructor
        Course c1 = new Course("Java Bootcamp", new int[]{90, 95});
        Course c2 = new Course(c1);
        c2.setFirstScore(100);
        c1.show("Ex5 (Original)");
        c2.show("Ex5 (Copied & Modified)");

        // 6. Private constructor (Singleton)
        AppDatabase db1 = AppDatabase.getInstance();
        AppDatabase db2 = AppDatabase.getInstance();
        System.out.println("Ex6 (Singleton): dbName=" + db1.getDbName() + ", sameInstance=" + (db1 == db2));

        // 7. Constructor chaining (this() & super())
        new ElectricCar("Model 3");
    }
}
