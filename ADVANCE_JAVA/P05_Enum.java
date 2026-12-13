package Advance_java;

import java.util.EnumMap;
import java.util.EnumSet;

/**
 * 5. ENUM BASICS IN JAVA (5 Examples: Easy to Hard)
 */

// Ex1 (Easy): Simple Enum declaration
enum WeekDay {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

// Ex5 (Hard): Enum implementing an Interface
interface AccessCheck {
    boolean canDelete();
}

enum UserRole implements AccessCheck {
    ADMIN {
        @Override
        public boolean canDelete() { return true; }
    },
    EDITOR {
        @Override
        public boolean canDelete() { return false; }
    },
    VIEWER {
        @Override
        public boolean canDelete() { return false; }
    }
}

public class P05_Enum {

    public static void main(String[] args) {
        // Ex1 (Easy): Basic usage & == comparison
        WeekDay today = WeekDay.WEDNESDAY;
        System.out.println("Ex1: Today is " + today + " (is Wednesday? " + (today == WeekDay.WEDNESDAY) + ")");

        // Ex2 (Easy): values() and ordinal()
        System.out.print("Ex2 (All days with ordinal): ");
        for (WeekDay d : WeekDay.values()) {
            System.out.print(d + "(" + d.ordinal() + ") ");
        }
        System.out.println();

        // Ex3 (Medium): valueOf(String) with safe handling
        String input = "FRIDAY";
        try {
            WeekDay parsed = WeekDay.valueOf(input);
            System.out.println("Ex3: Parsed enum = " + parsed);
        } catch (IllegalArgumentException e) {
            System.out.println("Ex3: Invalid enum name: " + input);
        }

        // Ex4 (Medium): EnumSet and EnumMap (high-performance collections for enums)
        EnumSet<WeekDay> weekend = EnumSet.of(WeekDay.SATURDAY, WeekDay.SUNDAY);
        EnumMap<WeekDay, String> schedule = new EnumMap<>(WeekDay.class);
        schedule.put(WeekDay.MONDAY, "Standup Meeting");
        schedule.put(WeekDay.FRIDAY, "Demo Day");
        System.out.println("Ex4: Weekend=" + weekend + ", Monday task=" + schedule.get(WeekDay.MONDAY));

        // Ex5 (Hard): Enum implementing an interface
        for (UserRole role : UserRole.values()) {
            System.out.println("Ex5: " + role + " canDelete? " + role.canDelete());
        }
    }
}
