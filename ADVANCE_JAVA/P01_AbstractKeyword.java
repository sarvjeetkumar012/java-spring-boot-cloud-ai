package Advance_java;

/**
 * 1. ABSTRACT KEYWORD IN JAVA (5 Examples: Easy to Hard)
 * - abstract class cannot be instantiated directly.
 * - Can contain abstract methods (no body) AND concrete methods (with body).
 */

// Ex1 (Easy): Basic Abstract Class with one abstract method
abstract class Shape2D {
    abstract double area();

    void displayType() {
        System.out.println("Ex1: This is a 2D shape.");
    }
}

class Square extends Shape2D {
    double side;

    Square(double side) {
        this.side = side;
    }

    @Override
    double area() {
        return side * side;
    }
}

// Ex2 (Easy): Abstract Class with Constructor and Fields
abstract class Appliance {
    String brand;

    Appliance(String brand) {
        this.brand = brand;
    }

    abstract void operate();
}

class Fan extends Appliance {
    Fan(String brand) {
        super(brand);
    }

    @Override
    void operate() {
        System.out.println("Ex2: " + brand + " Fan is spinning.");
    }
}

// Ex3 (Medium): Partial Implementation (Abstract subclass)
abstract class Transport {
    abstract void start();
    abstract void stop();
}

abstract class TwoWheeler extends Transport {
    @Override
    void start() {
        System.out.println("Ex3: TwoWheeler started with kick/button.");
    }
    // stop() is still abstract -> must be implemented by concrete subclass
}

class Scooter extends TwoWheeler {
    @Override
    void stop() {
        System.out.println("Ex3: Scooter stopped using disc brakes.");
    }
}

// Ex4 (Medium): Template Method Pattern (final template calling abstract hooks)
abstract class DataExporter {
    // Template method defines the fixed workflow
    public final void export() {
        readData();
        formatData();
        saveFile();
    }

    abstract void readData();
    abstract void formatData();

    void saveFile() {
        System.out.println("Ex4: File saved to disk.");
    }
}

class CsvExporter extends DataExporter {
    @Override
    void readData() { System.out.println("Ex4: Reading DB rows..."); }

    @Override
    void formatData() { System.out.println("Ex4: Formatting as CSV..."); }
}

// Ex5 (Hard): Polymorphic Array of Abstract References (Payroll System)
abstract class Staff {
    String name;

    Staff(String name) { this.name = name; }

    abstract double calculatePay();
}

class SalariedStaff extends Staff {
    double monthlySalary;

    SalariedStaff(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    double calculatePay() { return monthlySalary; }
}

class HourlyStaff extends Staff {
    double rate;
    int hours;

    HourlyStaff(String name, double rate, int hours) {
        super(name);
        this.rate = rate;
        this.hours = hours;
    }

    @Override
    double calculatePay() { return rate * hours; }
}

public class P01_AbstractKeyword {

    public static void main(String[] args) {
        // Ex1
        Shape2D sq = new Square(5);
        sq.displayType();
        System.out.println("Ex1: Square area = " + sq.area());

        // Ex2
        Appliance fan = new Fan("Dyson");
        fan.operate();

        // Ex3
        Transport scooter = new Scooter();
        scooter.start();
        scooter.stop();

        // Ex4
        DataExporter exporter = new CsvExporter();
        exporter.export();

        // Ex5
        Staff[] payroll = {
            new SalariedStaff("Aarav", 4500),
            new HourlyStaff("Diya", 50, 120)
        };
        for (Staff s : payroll) {
            System.out.println("Ex5: " + s.name + " Pay = $" + s.calculatePay());
        }
    }
}
