package CORE_JAVA;

/**
 * 22. STRING BASICS (6 Examples: Easy to Hard)
 */
public class P22_String {

    public static void main(String[] args) {
        // Example 1 (Easy): String Literal vs new String()
        String s1 = "Java";
        String s2 = "Java";              // Reuses String Pool
        String s3 = new String("Java");  // New Heap object

        System.out.println("Ex1: s1 == s2: " + (s1 == s2));           // true
        System.out.println("Ex1: s1 == s3: " + (s1 == s3));           // false
        System.out.println("Ex1: s1.equals(s3): " + s1.equals(s3));   // true

        // Example 2 (Easy): Concatenation & length
        String first = "Core";
        String second = "Java";
        String combined = first + " " + second;
        System.out.println("Ex2: '" + combined + "' length = " + combined.length());

        // Example 3 (Medium): Accessing characters and substrings
        String word = "Programming";
        System.out.println("Ex3: charAt(0) = " + word.charAt(0) + ", substring(0, 4) = " + word.substring(0, 4));

        // Example 4 (Medium): Reverse a String
        String orig = "Hello";
        String rev = "";
        for (int i = orig.length() - 1; i >= 0; i--) {
            rev += orig.charAt(i);
        }
        System.out.println("Ex4: Reverse of '" + orig + "' = '" + rev + "'");

        // Example 5 (Hard): Palindrome String Check (case-insensitive)
        String input = "Madam";
        String lower = input.toLowerCase();
        boolean isPal = true;
        for (int i = 0, j = lower.length() - 1; i < j; i++, j--) {
            if (lower.charAt(i) != lower.charAt(j)) {
                isPal = false;
                break;
            }
        }
        System.out.println("Ex5: Is '" + input + "' palindrome? " + isPal);

        // Example 6 (Hard): Count Vowels and Consonants
        String sentence = "Java Spring Boot";
        int vowels = 0, consonants = 0;
        for (char ch : sentence.toLowerCase().toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {
                if ("aeiou".indexOf(ch) != -1) vowels++;
                else consonants++;
            }
        }
        System.out.println("Ex6: Vowels = " + vowels + ", Consonants = " + consonants);
    }
}
