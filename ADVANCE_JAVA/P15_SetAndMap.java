package Advance_java;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * 15. SET AND MAP IN JAVA COLLECTIONS (5 Examples: Easy to Hard)
 * - Set: No duplicate elements (HashSet, LinkedHashSet, TreeSet)
 * - Map: Key-Value pairs, unique keys (HashMap, LinkedHashMap, TreeMap)
 */
public class P15_SetAndMap {

    public static void main(String[] args) {
        // Ex1 (Easy): HashSet (unique elements) & HashMap (key-value pairs)
        Set<String> tags = new HashSet<>();
        tags.add("Java");
        tags.add("Spring");
        tags.add("Java"); // Duplicate ignored

        Map<Integer, String> users = new HashMap<>();
        users.put(101, "Aarav");
        users.put(102, "Diya");
        users.put(101, "Aarav Sharma"); // Overwrites value for key 101

        System.out.println("Ex1 (HashSet): " + tags);
        System.out.println("Ex1 (HashMap): " + users + ", get(102)=" + users.get(102));

        // Ex2 (Easy): Insertion Order (Linked*) vs Sorted Order (Tree*)
        List<String> rawItems = List.of("Banana", "Apple", "Mango", "Apple");
        Set<String> linkedSet = new LinkedHashSet<>(rawItems);
        Set<String> treeSet = new TreeSet<>(rawItems);

        Map<String, Integer> linkedMap = new LinkedHashMap<>();
        linkedMap.put("Z", 1);
        linkedMap.put("A", 2);
        Map<String, Integer> treeMap = new TreeMap<>(linkedMap);

        System.out.println("Ex2 (LinkedHashSet): " + linkedSet + " | (TreeSet): " + treeSet);
        System.out.println("Ex2 (LinkedHashMap): " + linkedMap + " | (TreeMap): " + treeMap);

        // Ex3 (Medium): Set Operations (Union, Intersection, Difference)
        Set<Integer> a = new HashSet<>(Set.of(1, 2, 3, 4));
        Set<Integer> b = new HashSet<>(Set.of(3, 4, 5, 6));

        Set<Integer> union = new HashSet<>(a);
        union.addAll(b);

        Set<Integer> intersection = new HashSet<>(a);
        intersection.retainAll(b);

        Set<Integer> difference = new HashSet<>(a);
        difference.removeAll(b);

        System.out.println("Ex3: Union=" + union + ", Intersection=" + intersection + ", A-B=" + difference);

        // Ex4 (Medium): Iterating & Safe Map Updates (entrySet, getOrDefault, merge)
        Map<String, Integer> stock = new HashMap<>();
        stock.put("Laptop", 5);
        stock.put("Mouse", 12);
        stock.merge("Laptop", 3, Integer::sum); // 5 + 3 = 8
        stock.merge("Keyboard", 7, Integer::sum); // Inserts 7 if absent

        System.out.print("Ex4 (Inventory): ");
        for (Map.Entry<String, Integer> entry : stock.entrySet()) {
            System.out.print(entry.getKey() + "=" + entry.getValue() + " ");
        }
        System.out.println("| Monitor=" + stock.getOrDefault("Monitor", 0));

        // Ex5 (Hard): Word Frequency Counter + Grouping Unique Words by First Letter
        String sentence = "java is fast and java is fun and powerful";
        Map<String, Integer> freq = new HashMap<>();
        Map<Character, Set<String>> grouped = new TreeMap<>();

        for (String word : sentence.split("\\s+")) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
            grouped.computeIfAbsent(word.charAt(0), k -> new TreeSet<>()).add(word);
        }

        System.out.println("Ex5 (Word Frequency): " + freq);
        System.out.println("Ex5 (Grouped by 1st letter): " + grouped);
    }
}
