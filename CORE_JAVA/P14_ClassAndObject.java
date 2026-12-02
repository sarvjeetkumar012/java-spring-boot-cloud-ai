package CORE_JAVA;

/**
 * 14. CLASS AND OBJECT (6 Examples: Easy to Hard)
 */

// Ex1 (Easy): Simple class with fields and a method
class Car {
    String brand;
    int speed;

    void drive() {
        System.out.println("Ex1: " + brand + " is driving at " + speed + " km/h");
    }
}

// Ex2 (Easy): Class with Constructor
class Book {
    String title;
    double price;

    Book(String title, double price) {
        this.title = title;
        this.price = price;
    }

    void display() {
        System.out.println("Ex2: Book '" + title + "' costs $" + price);
    }
}

// Ex3 (Medium): Encapsulation with private fields and getters/setters
class BankAccount {
    private String holder;
    private double balance;

    BankAccount(String holder, double balance) {
        this.holder = holder;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) balance -= amount;
    }

    public void printSummary() {
        System.out.println("Ex3: " + holder + "'s Balance = $" + balance);
    }
}

// Ex4 (Medium): Multiple objects interacting (Rectangle comparison)
class Rectangle {
    int width, height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    int area() {
        return width * height;
    }

    boolean isLargerThan(Rectangle other) {
        return this.area() > other.area();
    }
}

// Ex5 (Hard): Static counter tracking total objects created
class Employee {
    static int count = 0;
    int id;
    String name;

    Employee(String name) {
        this.id = ++count;
        this.name = name;
    }

    void show() {
        System.out.println("Ex5: Emp ID=" + id + ", Name=" + name + " (Total Emps=" + count + ")");
    }
}

// Ex6 (Hard): Object Composition (Has-A Relationship)
class Engine {
    int horsepower;
    Engine(int horsepower) { this.horsepower = horsepower; }
}

class SportsCar {
    String model;
    Engine engine; // SportsCar HAS-A Engine

    SportsCar(String model, Engine engine) {
        this.model = model;
        this.engine = engine;
    }

    void specs() {
        System.out.println("Ex6: " + model + " with " + engine.horsepower + " HP engine");
    }
}

public class P14_ClassAndObject {
    public static void main(String[] args) {
        // Ex1
        Car car = new Car();
        car.brand = "Toyota";
        car.speed = 80;
        car.drive();

        // Ex2
        Book book = new Book("Effective Java", 45.0);
        book.display();

        // Ex3
        BankAccount acc = new BankAccount("Rohan", 1000);
        acc.deposit(500);
        acc.withdraw(200);
        acc.printSummary();

        // Ex4
        Rectangle r1 = new Rectangle(10, 5);
        Rectangle r2 = new Rectangle(6, 7);
        System.out.println("Ex4: Is r1 larger than r2? " + r1.isLargerThan(r2));

        // Ex5
        Employee e1 = new Employee("Ananya");
        Employee e2 = new Employee("Vikram");
        e1.show();
        e2.show();

        // Ex6
        Engine v8 = new Engine(650);
        SportsCar sc = new SportsCar("Mustang GT", v8);
        sc.specs();
    }
}
