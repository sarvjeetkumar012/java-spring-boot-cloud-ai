package CORE_JAVA;

/**
 * 25. STRINGBUFFER AND STRINGBUILDER (6 Examples: Easy to Hard)
 * Both are mutable.
 * - StringBuffer: Thread-safe (synchronized), slightly slower.
 * - StringBuilder: Not thread-safe, faster (preferred in single-threaded code).
 */
public class P25_StringBufferAndBuilder {

    public static void main(String[] args) {
        // Example 1 (Easy): append() and toString() with StringBuilder
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" Java");
        sb.append(25);
        System.out.println("Ex1 (StringBuilder append): " + sb);

        // Example 2 (Easy): insert(), replace(), delete() with StringBuffer
        StringBuffer sbuf = new StringBuffer("I love Python");
        sbuf.replace(7, 13, "Java");
        sbuf.insert(7, "Core ");
        System.out.println("Ex2 (StringBuffer insert/replace): " + sbuf);
        sbuf.delete(2, 7);
        System.out.println("Ex2 (After delete): " + sbuf);

        // Example 3 (Medium): reverse() method
        StringBuilder rev = new StringBuilder("SpringBoot");
        System.out.println("Ex3 (Reverse): " + rev.reverse());

        // Example 4 (Medium): capacity() growth in StringBuffer / StringBuilder
        StringBuilder cap = new StringBuilder(); // Default capacity = 16
        System.out.println("Ex4: Initial capacity = " + cap.capacity());
        cap.append("12345678901234567"); // 17 chars exceeds 16 -> grows to (16*2)+2 = 34
        System.out.println("Ex4: After 17 chars capacity = " + cap.capacity());

        // Example 5 (Hard): Reverse each word in a sentence while keeping word order
        String input = "Core Java Rocks";
        String[] words = input.split(" ");
        StringBuilder result = new StringBuilder();
        for (String w : words) {
            result.append(new StringBuilder(w).reverse()).append(" ");
        }
        System.out.println("Ex5 (Reverse each word): '" + result.toString().trim() + "'");

        // Example 6 (Hard): Thread-safety demonstration (StringBuffer is synchronized)
        StringBuffer threadSafeBuffer = new StringBuffer();
        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                threadSafeBuffer.append("x");
            }
        };
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Ex6 (StringBuffer length from 2 threads): " + threadSafeBuffer.length() + " (expected 2000)");
    }
}
