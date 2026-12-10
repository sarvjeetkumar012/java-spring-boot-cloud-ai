package CORE_JAVA;

/**
 * 34. POLYMORPHISM IN JAVA (5 Examples: Easy to Hard)
 * Polymorphism = "Many Forms"
 * 1. Compile-Time Polymorphism (Method Overloading)
 * 2. Runtime Polymorphism (Method Overriding + Upcasting)
 */

// Ex1 (Easy): Compile-Time Polymorphism (Method Overloading)
class AreaHelper {
    double area(int side) {
        return side * side;
    }

    double area(int length, int width) {
        return length * width;
    }

    double area(double radius) {
        return Math.PI * radius * radius;
    }
}

// Ex2 (Easy): Runtime Polymorphism (Method Overriding & Upcasting)
class MediaPlayer {
    void play() {
        System.out.println("Ex2: Playing generic media...");
    }
}

class AudioPlayer extends MediaPlayer {
    @Override
    void play() {
        System.out.println("Ex2: Playing MP3 audio...");
    }
}

class VideoPlayer extends MediaPlayer {
    @Override
    void play() {
        System.out.println("Ex2: Playing 4K video...");
    }
}

// Ex3 (Medium): Polymorphic Array (Uniformly processing different subtypes)
abstract class StaffMember {
    String name;

    StaffMember(String name) {
        this.name = name;
    }

    abstract double calculateBonus();
}

class Developer extends StaffMember {
    Developer(String name) { super(name); }

    @Override
    double calculateBonus() { return 5000.0; }
}

class Manager extends StaffMember {
    Manager(String name) { super(name); }

    @Override
    double calculateBonus() { return 9000.0; }
}

// Ex4 (Medium): Interface-Based Polymorphism (Pluggable Implementations)
interface StorageService {
    void saveFile(String fileName);
}

class LocalStorage implements StorageService {
    @Override
    public void saveFile(String fileName) {
        System.out.println("Ex4: Saved '" + fileName + "' to Local Disk.");
    }
}

class CloudStorage implements StorageService {
    @Override
    public void saveFile(String fileName) {
        System.out.println("Ex4: Uploaded '" + fileName + "' to Cloud Bucket.");
    }
}

// Ex5 (Hard): Covariant Return Type + Safe Downcasting with instanceof
class BaseDocument {
    String title() { return "Base Document"; }
}

class PdfDocument extends BaseDocument {
    @Override
    String title() { return "PDF Report"; }

    void compressPdf() {
        System.out.println("Ex5: Compressing PDF document...");
    }
}

class DocumentGenerator {
    BaseDocument generate() {
        return new BaseDocument();
    }
}

class PdfGenerator extends DocumentGenerator {
    @Override
    PdfDocument generate() { // Covariant return type (subtype of BaseDocument)
        return new PdfDocument();
    }
}

public class P34_Polymorphism {

    static void backup(StorageService storage, String file) {
        storage.saveFile(file); // Works with any StorageService implementation
    }

    public static void main(String[] args) {
        // Ex1: Compile-time polymorphism
        AreaHelper helper = new AreaHelper();
        System.out.printf("Ex1: Square=%.1f, Rect=%.1f, Circle=%.2f%n",
                helper.area(4), helper.area(4, 6), helper.area(3.0));

        // Ex2: Runtime polymorphism (upcasting)
        MediaPlayer player;
        player = new AudioPlayer();
        player.play();
        player = new VideoPlayer();
        player.play();

        // Ex3: Polymorphic array dispatch
        StaffMember[] team = { new Developer("Aarav"), new Manager("Diya") };
        for (StaffMember member : team) {
            System.out.println("Ex3: " + member.name + " Bonus = $" + member.calculateBonus());
        }

        // Ex4: Interface polymorphism
        backup(new LocalStorage(), "notes.txt");
        backup(new CloudStorage(), "backup.zip");

        // Ex5: Covariant return type & instanceof downcasting
        DocumentGenerator gen = new PdfGenerator();
        BaseDocument doc = gen.generate();
        System.out.println("Ex5: Generated -> " + doc.title());
        if (doc instanceof PdfDocument pdf) {
            pdf.compressPdf();
        }
    }
}
