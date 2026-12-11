package CORE_JAVA;

/**
 * 38. UPCASTING AND DOWNCASTING IN JAVA (5 Examples: Easy to Hard)
 * - Upcasting (Child -> Parent): Implicit, always safe, restricts access to Parent members.
 * - Downcasting (Parent -> Child): Explicit, unsafe unless checked with instanceof.
 */

class Machine {
    void powerOn() {
        System.out.println("Machine powered on.");
    }
}

class CoffeeMaker extends Machine {
    @Override
    void powerOn() {
        System.out.println("CoffeeMaker warming up...");
    }

    void brewEspresso() {
        System.out.println("Ex3: Brewing fresh espresso!");
    }
}

class WashingMachine extends Machine {
    @Override
    void powerOn() {
        System.out.println("WashingMachine ready for cycle.");
    }

    void spinDry() {
        System.out.println("Ex5: Spinning dry at 1200 RPM.");
    }
}

// Ex2 (Easy): Interface Upcasting
interface Drivable {
    void drive();
}

class ElectricScooter implements Drivable {
    @Override
    public void drive() {
        System.out.println("Ex2: ElectricScooter gliding silently.");
    }

    void chargeBattery() {
        System.out.println("Charging scooter battery.");
    }
}

public class P38_UpcastingAndDowncasting {

    public static void main(String[] args) {
        // Ex1 (Easy): Implicit Upcasting (Child -> Parent)
        Machine m1 = new CoffeeMaker(); // Upcasting
        m1.powerOn(); // Calls overridden CoffeeMaker.powerOn()
        // m1.brewEspresso(); // Compile error: Machine reference doesn't see brewEspresso()

        // Ex2 (Easy): Upcasting to an Interface
        Drivable ride = new ElectricScooter();
        ride.drive();

        // Ex3 (Medium): Explicit Downcasting (Parent -> Child)
        CoffeeMaker cm = (CoffeeMaker) m1; // Safe because m1 actually holds a CoffeeMaker
        cm.brewEspresso();

        // Ex4 (Medium): Preventing ClassCastException using instanceof
        Machine m2 = new WashingMachine();
        if (m2 instanceof CoffeeMaker) {
            CoffeeMaker wrong = (CoffeeMaker) m2;
            wrong.brewEspresso();
        } else {
            System.out.println("Ex4: Safe check prevented ClassCastException (m2 is not a CoffeeMaker).");
        }

        // Ex5 (Hard): Heterogeneous array (Upcasting) + Pattern Matching Downcasting (Java 16+)
        Machine[] appliances = { new CoffeeMaker(), new WashingMachine() };
        for (Machine appliance : appliances) {
            appliance.powerOn();
            if (appliance instanceof WashingMachine wm) {
                wm.spinDry();
            }
        }
    }
}
