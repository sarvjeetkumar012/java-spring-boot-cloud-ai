package CORE_JAVA;

/**
 * 23. MUTABLE AND IMMUTABLE (6 Examples: Easy to Hard)
 */

// Ex4 (Medium): Custom Immutable Class (final class, private final fields, no setters)
final class ImmutableUser {
    private final String username;
    private final int id;

    public ImmutableUser(String username, int id) {
        this.username = username;
        this.id = id;
    }

    public String getUsername() { return username; }
    public int getId() { return id; }
}

// Ex5 (Hard): Custom Immutable Class with Defensive Copy for a Mutable Field (int[])
final class ImmutableScores {
    private final String student;
    private final int[] scores;

    public ImmutableScores(String student, int[] scores) {
        this.student = student;
        this.scores = scores.clone(); // Defensive copy on construction
    }

    public String getStudent() { return student; }

    public int[] getScores() {
        return scores.clone(); // Defensive copy on return
    }
}

public class P23_MutableAndImmutable {

    public static void main(String[] args) {
        // Example 1 (Easy): String is Immutable
        String s = "Hello";
        s.concat(" World"); // Creates a new String, 's' is NOT modified
        System.out.println("Ex1 (Immutable String): s = " + s);
        s = s.concat(" World"); // Must reassign reference
        System.out.println("Ex1 (After reassign): s = " + s);

        // Example 2 (Easy): StringBuilder is Mutable
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World"); // Modifies the same object in-place
        System.out.println("Ex2 (Mutable StringBuilder): sb = " + sb);

        // Example 3 (Medium): Array is Mutable
        int[] nums = {10, 20, 30};
        nums[1] = 99; // Mutated in-place
        System.out.println("Ex3 (Mutable Array): nums[1] = " + nums[1]);

        // Example 4 (Medium): Custom Immutable Class
        ImmutableUser user = new ImmutableUser("aarav_01", 101);
        System.out.println("Ex4 (ImmutableUser): " + user.getUsername() + ", id=" + user.getId());

        // Example 5 (Hard): Defensive Copying protects immutability
        int[] raw = {90, 85, 88};
        ImmutableScores immScores = new ImmutableScores("Diya", raw);
        raw[0] = 0; // Modifying original array does NOT affect ImmutableScores
        immScores.getScores()[1] = 0; // Modifying returned copy does NOT affect it either
        System.out.println("Ex5 (Defensive Copy): scores[0]=" + immScores.getScores()[0]
                + ", scores[1]=" + immScores.getScores()[1]);

        // Example 6 (Hard): Performance difference (Immutable String vs Mutable StringBuilder in loop)
        long start1 = System.nanoTime();
        String strConcat = "";
        for (int i = 0; i < 1000; i++) strConcat += "a";
        long time1 = System.nanoTime() - start1;

        long start2 = System.nanoTime();
        StringBuilder sbConcat = new StringBuilder();
        for (int i = 0; i < 1000; i++) sbConcat.append("a");
        long time2 = System.nanoTime() - start2;

        System.out.println("Ex6 (1000 appends): String ns=" + time1 + ", StringBuilder ns=" + time2
                + " (lengths=" + strConcat.length() + "/" + sbConcat.length() + ")");
    }
}
