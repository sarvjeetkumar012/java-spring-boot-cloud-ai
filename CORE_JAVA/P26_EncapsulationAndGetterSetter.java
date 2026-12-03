package CORE_JAVA;

/**
 * 26. ENCAPSULATION, GETTERS AND SETTERS (6 Examples: Easy to Hard)
 * Encapsulation = Wrapping data (private fields) + methods (public getters/setters)
 * into a single unit (class) and hiding internal state from direct external access.
 */

// Example 1 (Easy): Basic Encapsulation with Getter and Setter
class Person {
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

// Example 2 (Easy): Setter with Validation (Preventing invalid state)
class Product {
    private String title;
    private double price;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title != null && !title.isBlank()) {
            this.title = title;
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Ex2 Warning: Price cannot be negative! Keeping old value: " + this.price);
        }
    }
}

// Example 3 (Medium): Read-Only & Write-Only Fields
class Config {
    private final String appId; // Read-only (getter only, set via constructor)
    private String apiSecret;   // Write-only (setter only, never exposed)

    public Config(String appId) {
        this.appId = appId;
    }

    public String getAppId() {
        return appId;
    }

    public void setApiSecret(String apiSecret) {
        this.apiSecret = apiSecret;
    }

    public boolean verifySecret(String attempt) {
        return apiSecret != null && apiSecret.equals(attempt);
    }
}

// Example 4 (Medium): Computed Getter (No direct stored field for BMI)
class HealthProfile {
    private double weightKg;
    private double heightMeters;

    public HealthProfile(double weightKg, double heightMeters) {
        setWeightKg(weightKg);
        setHeightMeters(heightMeters);
    }

    public double getWeightKg() { return weightKg; }
    public void setWeightKg(double weightKg) {
        if (weightKg > 0) this.weightKg = weightKg;
    }

    public double getHeightMeters() { return heightMeters; }
    public void setHeightMeters(double heightMeters) {
        if (heightMeters > 0) this.heightMeters = heightMeters;
    }

    // Computed getter
    public double getBmi() {
        return weightKg / (heightMeters * heightMeters);
    }
}

// Example 5 (Hard): Encapsulated BankWallet with Business Rules
class BankWallet {
    private final String accountNumber;
    private double balance;
    private boolean locked;

    public BankWallet(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = Math.max(0, initialBalance);
        this.locked = false;
    }

    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }
    public boolean isLocked() { return locked; }

    public void setLocked(boolean locked) {
        this.locked = locked;
    }

    public void deposit(double amount) {
        if (locked) {
            System.out.println("Ex5: Account is locked. Deposit denied.");
            return;
        }
        if (amount > 0) {
            balance += amount;
        }
    }

    public boolean withdraw(double amount) {
        if (locked || amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }
}

// Example 6 (Hard): Defensive Copying in Getter & Setter for Mutable Array
class ExamRecord {
    private String studentName;
    private int[] marks;

    public ExamRecord(String studentName, int[] marks) {
        this.studentName = studentName;
        setMarks(marks);
    }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public int[] getMarks() {
        return marks.clone(); // Protects internal array from external modification
    }

    public void setMarks(int[] marks) {
        if (marks != null) {
            this.marks = marks.clone(); // Protects against caller mutating input array later
        }
    }
}

public class P26_EncapsulationAndGetterSetter {

    public static void main(String[] args) {
        // Ex1
        Person p = new Person();
        p.setName("Aarav");
        p.setAge(21);
        System.out.println("Ex1: Name=" + p.getName() + ", Age=" + p.getAge());

        // Ex2
        Product prod = new Product();
        prod.setTitle("Mechanical Keyboard");
        prod.setPrice(79.99);
        prod.setPrice(-10.0); // Rejected by validation
        System.out.println("Ex2: " + prod.getTitle() + " = $" + prod.getPrice());

        // Ex3
        Config cfg = new Config("APP-901");
        cfg.setApiSecret("s3cr3t");
        System.out.println("Ex3: AppId=" + cfg.getAppId() + ", Secret valid=" + cfg.verifySecret("s3cr3t"));

        // Ex4
        HealthProfile hp = new HealthProfile(70, 1.75);
        System.out.printf("Ex4: BMI = %.2f%n", hp.getBmi());

        // Ex5
        BankWallet wallet = new BankWallet("ACC-1001", 500);
        wallet.deposit(250);
        boolean withdrew = wallet.withdraw(300);
        System.out.println("Ex5: Withdrew 300? " + withdrew + ", Balance = $" + wallet.getBalance());

        // Ex6
        int[] initial = {85, 90, 95};
        ExamRecord record = new ExamRecord("Diya", initial);
        initial[0] = 0; // Mutating original array does NOT affect ExamRecord
        int[] fetched = record.getMarks();
        fetched[1] = 0; // Mutating returned array does NOT affect ExamRecord
        System.out.println("Ex6: Protected marks[0]=" + record.getMarks()[0] + ", marks[1]=" + record.getMarks()[1]);
    }
}
