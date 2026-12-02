package CORE_JAVA;

import java.util.Arrays;

/**
 * 24. STRING METHODS & ALGORITHMS (6 Examples: Easy to Hard)
 */
public class P24_StringMethods {

    public static void main(String[] args) {
        // Example 1 (Easy): trim, toUpperCase, toLowerCase, contains
        String raw = "   Core Java Programming   ";
        String clean = raw.trim();
        System.out.println("Ex1: Trimmed='" + clean + "', Upper='" + clean.toUpperCase()
                + "', Contains 'Java'=" + clean.contains("Java"));

        // Example 2 (Easy): replace and startsWith / endsWith
        String file = "report_2025.pdf";
        System.out.println("Ex2: Replace=" + file.replace("2025", "2026")
                + ", isPDF=" + file.endsWith(".pdf"));

        // Example 3 (Medium): split() and join()
        String csv = "Java,Spring,Docker,SQL";
        String[] skills = csv.split(",");
        System.out.println("Ex3: Split=" + Arrays.toString(skills)
                + ", Joined='" + String.join(" | ", skills) + "'");

        // Example 4 (Medium): Count words in a sentence
        String sentence = "Java is   powerful and   platform independent";
        String[] words = sentence.trim().split("\\s+");
        System.out.println("Ex4: Word count = " + words.length);

        // Example 5 (Hard): Check if two Strings are Anagrams
        String a = "Listen", b = "Silent";
        char[] arrA = a.toLowerCase().toCharArray();
        char[] arrB = b.toLowerCase().toCharArray();
        Arrays.sort(arrA);
        Arrays.sort(arrB);
        System.out.println("Ex5: Are '" + a + "' and '" + b + "' anagrams? " + Arrays.equals(arrA, arrB));

        // Example 6 (Hard): Find first non-repeating character
        String str = "swiss";
        char firstUnique = '_';
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (str.indexOf(c) == str.lastIndexOf(c)) {
                firstUnique = c;
                break;
            }
        }
        System.out.println("Ex6: First non-repeating char in '" + str + "' = '" + firstUnique + "'");
    }
}
