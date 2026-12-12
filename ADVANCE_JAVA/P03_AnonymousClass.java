package ADVANCE_JAVA;

import java.util.Arrays;
import java.util.Comparator;

/**
 * 3. ANONYMOUS INNER CLASS IN JAVA (5 Examples: Easy to Hard)
 * A nameless class defined and instantiated in a single expression.
 */

// Ex1 (Easy): Extending a concrete class anonymously
class Greeting {
    void sayHello() {
        System.out.println("Hello!");
    }
}

// Ex2 (Easy): Implementing an abstract class anonymously
abstract class TaskRunner {
    abstract void runTask();
}

// Ex3 (Medium): Implementing an interface anonymously
interface ClickListener {
    void onClick(String buttonName);
}

public class P03_AnonymousClass {

    public static void main(String[] args) {
        // Ex1: Anonymous subclass of Greeting
        Greeting customGreeting = new Greeting() {
            @Override
            void sayHello() {
                System.out.println("Ex1: Namaste from Anonymous Class!");
            }
        };
        customGreeting.sayHello();

        // Ex2: Anonymous implementation of abstract class
        TaskRunner backupTask = new TaskRunner() {
            @Override
            void runTask() {
                System.out.println("Ex2: Running nightly database backup...");
            }
        };
        backupTask.runTask();

        // Ex3: Anonymous implementation of an interface
        ClickListener submitBtn = new ClickListener() {
            @Override
            public void onClick(String buttonName) {
                System.out.println("Ex3: Button '" + buttonName + "' clicked!");
            }
        };
        submitBtn.onClick("Submit");

        // Ex4 (Medium): Passing anonymous Comparator directly to Arrays.sort()
        String[] names = {"Zoya", "Aarav", "Kabir", "Diya"};
        Arrays.sort(names, new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                return Integer.compare(a.length(), b.length()); // Sort by length
            }
        });
        System.out.println("Ex4 (Sorted by length): " + Arrays.toString(names));

        // Ex5 (Hard): Anonymous Runnable with effectively-final local variable capture
        final String jobName = "EmailDigest";
        Thread worker = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Ex5: Executing async job -> " + jobName);
            }
        });
        worker.start();
        try {
            worker.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
