package CORE_JAVA;

/**
 * 35. DYNAMIC METHOD DISPATCH (DYNAMIC BINDING) IN JAVA (5 Examples: Easy to Hard)
 * Note: Java does not have a 'dynamic' keyword; instead, runtime dynamism is
 * achieved via Dynamic Method Dispatch (resolving overridden methods at runtime).
 */

// Ex1 (Easy): Basic Dynamic Method Dispatch
class Bank {
    double getInterestRate() {
        return 3.0;
    }
}

class SbiBank extends Bank {
    @Override
    double getInterestRate() {
        return 6.5;
    }
}

class HdfcBank extends Bank {
    @Override
    double getInterestRate() {
        return 7.0;
    }
}

// Ex2 (Easy): Dynamic Dispatch in Multilevel Hierarchy
class BaseAlert {
    void trigger() {
        System.out.println("Ex2: Base alert triggered");
    }
}

class WarningAlert extends BaseAlert {
    @Override
    void trigger() {
        System.out.println("Ex2: Warning alert triggered!");
    }
}

class CriticalAlert extends WarningAlert {
    @Override
    void trigger() {
        System.out.println("Ex2: CRITICAL alert triggered!!!");
    }
}

// Ex3 (Medium): Methods are Dynamically Bound, Fields are Statically Bound!
class ParentNode {
    String label = "ParentField";

    void showLabel() {
        System.out.println("Ex3 (Method): ParentNode");
    }
}

class ChildNode extends ParentNode {
    String label = "ChildField";

    @Override
    void showLabel() {
        System.out.println("Ex3 (Method): ChildNode");
    }
}

// Ex4 (Medium): Dynamic Dispatch via Abstract Class Strategy
abstract class Compression {
    abstract void compress(String file);
}

class ZipCompression extends Compression {
    @Override
    void compress(String file) {
        System.out.println("Ex4: Compressing '" + file + "' as .zip");
    }
}

class RarCompression extends Compression {
    @Override
    void compress(String file) {
        System.out.println("Ex4: Compressing '" + file + "' as .rar");
    }
}

// Ex5 (Hard): Runtime Strategy Selection using Dynamic Dispatch
class DiscountStrategy {
    double applyDiscount(double amount) {
        return amount;
    }
}

class FestiveDiscount extends DiscountStrategy {
    @Override
    double applyDiscount(double amount) {
        return amount * 0.85;
    }
}

class VipDiscount extends DiscountStrategy {
    @Override
    double applyDiscount(double amount) {
        return amount * 0.70;
    }
}

public class P35_DynamicMethodDispatch {

    static DiscountStrategy pickStrategy(String customerType) {
        return switch (customerType) {
            case "VIP" -> new VipDiscount();
            case "FESTIVE" -> new FestiveDiscount();
            default -> new DiscountStrategy();
        };
    }

    public static void main(String[] args) {
        // Ex1
        Bank b;
        b = new SbiBank();
        System.out.println("Ex1: SBI Rate = " + b.getInterestRate() + "%");
        b = new HdfcBank();
        System.out.println("Ex1: HDFC Rate = " + b.getInterestRate() + "%");

        // Ex2
        BaseAlert alert = new CriticalAlert();
        alert.trigger();

        // Ex3: Field uses reference type (ParentNode), Method uses runtime object (ChildNode)
        ParentNode node = new ChildNode();
        System.out.println("Ex3 (Field): " + node.label);
        node.showLabel();

        // Ex4
        Compression[] tools = { new ZipCompression(), new RarCompression() };
        for (Compression tool : tools) {
            tool.compress("project_backup");
        }

        // Ex5
        DiscountStrategy strategy = pickStrategy("VIP");
        System.out.println("Ex5: Final Price for $1000 (VIP) = $" + strategy.applyDiscount(1000));
    }
}
