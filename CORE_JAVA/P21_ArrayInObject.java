package CORE_JAVA;

/**
 * 21. ARRAY OF OBJECTS (6 Examples: Easy to Hard)
 */
class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', marks=" + marks + "}";
    }
}

public class P21_ArrayInObject {

    public static void main(String[] args) {
        // Example 1 (Easy): Create an array of Student objects
        Student[] students = new Student[4];
        students[0] = new Student(1, "Aarav", 88.5);
        students[1] = new Student(2, "Diya", 94.0);
        students[2] = new Student(3, "Kabir", 72.0);
        students[3] = new Student(4, "Meera", 91.5);

        System.out.println("Ex1: All Students:");
        for (Student s : students) {
            System.out.println("  " + s);
        }

        // Example 2 (Easy): Calculate average marks across all Student objects
        double totalMarks = 0;
        for (Student s : students) {
            totalMarks += s.marks;
        }
        System.out.println("\nEx2: Class Average = " + (totalMarks / students.length));

        // Example 3 (Medium): Find the Topper (object with highest marks)
        Student topper = students[0];
        for (Student s : students) {
            if (s.marks > topper.marks) {
                topper = s;
            }
        }
        System.out.println("Ex3: Topper = " + topper.name + " (" + topper.marks + ")");

        // Example 4 (Medium): Search for a Student by name
        String searchName = "Kabir";
        Student found = null;
        for (Student s : students) {
            if (s.name.equalsIgnoreCase(searchName)) {
                found = s;
                break;
            }
        }
        System.out.println("Ex4: Search '" + searchName + "' -> " + found);

        // Example 5 (Hard): Filter students who scored >= 90
        System.out.println("Ex5: High Scorers (>= 90):");
        for (Student s : students) {
            if (s.marks >= 90) {
                System.out.println("  " + s.name + " -> " + s.marks);
            }
        }

        // Example 6 (Hard): Sort Student array by marks descending (Bubble Sort on objects)
        for (int i = 0; i < students.length - 1; i++) {
            for (int j = 0; j < students.length - 1 - i; j++) {
                if (students[j].marks < students[j + 1].marks) {
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }
        System.out.println("Ex6: Sorted by Marks (Descending):");
        for (Student s : students) {
            System.out.println("  " + s.name + " (" + s.marks + ")");
        }
    }
}
