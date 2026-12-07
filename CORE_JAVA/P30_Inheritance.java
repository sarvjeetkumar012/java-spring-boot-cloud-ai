package CORE_JAVA;

/**
 * 30. INHERITANCE IN JAVA (6 Examples: Easy to Hard)
 * Covers: Single, Multilevel, Hierarchical, super keyword, Method Overriding,
 * Dynamic Method Dispatch, final keyword, and instanceof.
 */

// Ex1 (Easy): Single Inheritance (Parent -> Child)
class Animal {
    String name;

    void eat() {
        System.out.println("Ex1: " + name + " is eating.");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Ex1: " + name + " is barking!");
    }
}

// Ex2 (Easy): Multilevel Inheritance (Grandparent -> Parent -> Child)
class LivingBeing {
    void breathe() {
        System.out.println("Ex2: Breathing oxygen...");
    }
}

class Mammal extends LivingBeing {
    void walk() {
        System.out.println("Ex2: Walking on land...");
    }
}

class Human extends Mammal {
    void speak() {
        System.out.println("Ex2: Speaking Java!");
    }
}

// Ex3 (Medium): Hierarchical Inheritance (One Parent -> Multiple Children)
class GeoShape {
    String color = "Blue";

    void info() {
        System.out.println("Ex3: Shape color is " + color);
    }
}

class GeoCircle extends GeoShape {
    double radius = 5.0;

    double area() {
        return Math.PI * radius * radius;
    }
}

class GeoRect extends GeoShape {
    double w = 4.0, h = 6.0;

    double area() {
        return w * h;
    }
}

// Ex4 (Medium): 'super' keyword (Parent constructor, field, and method)
class ParentDevice {
    String category = "Electronics";

    ParentDevice(String brand) {
        System.out.println("Ex4: ParentDevice constructor -> " + brand);
    }

    void status() {
        System.out.println("Ex4: ParentDevice status = ON");
    }
}

class SmartWatch extends ParentDevice {
    String category = "Wearable"; // Shadows parent field

    SmartWatch(String brand) {
        super(brand); // Must be first line in constructor
    }

    @Override
    void status() {
        super.status(); // Calls ParentDevice.status()
        System.out.println("Ex4: SmartWatch category=" + category + ", parentCategory=" + super.category);
    }
}

// Ex5 (Hard): Method Overriding & Dynamic Method Dispatch (Runtime Polymorphism)
class Payment {
    void pay(double amount) {
        System.out.println("Ex5: Processing generic payment of $" + amount);
    }
}

class UpiPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Ex5: Paid $" + amount + " via UPI");
    }
}

class CardPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Ex5: Paid $" + amount + " via Credit Card");
    }

    void showCashback() {
        System.out.println("Ex5: 2% Card Cashback applied!");
    }
}

// Ex6 (Hard): 'final' keyword in Inheritance (preventing override & subclassing)
class BaseRule {
    // final method cannot be overridden by subclasses
    final void securityCheck() {
        System.out.println("Ex6: Mandatory security check passed.");
    }
}

// final class cannot be extended by any other class
final class SecureRule extends BaseRule {
    void apply() {
        securityCheck();
        System.out.println("Ex6: SecureRule applied.");
    }
}

public class P30_Inheritance {

    public static void main(String[] args) {
        // Ex1: Single Inheritance
        Dog dog = new Dog();
        dog.name = "Buddy";
        dog.eat();
        dog.bark();

        // Ex2: Multilevel Inheritance
        Human human = new Human();
        human.breathe();
        human.walk();
        human.speak();

        // Ex3: Hierarchical Inheritance
        GeoCircle circle = new GeoCircle();
        GeoRect rect = new GeoRect();
        circle.info();
        System.out.printf("Ex3: Circle area=%.2f, Rect area=%.2f%n", circle.area(), rect.area());

        // Ex4: super keyword
        SmartWatch watch = new SmartWatch("Garmin");
        watch.status();

        // Ex5: Dynamic Method Dispatch & instanceof pattern matching
        Payment p1 = new UpiPayment();
        Payment p2 = new CardPayment();
        p1.pay(120.50);
        p2.pay(450.00);
        if (p2 instanceof CardPayment card) {
            card.showCashback(); // Safe downcast
        }

        // Ex6: final class and final method
        SecureRule rule = new SecureRule();
        rule.apply();
    }
}
