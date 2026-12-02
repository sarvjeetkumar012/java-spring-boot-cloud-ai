package CORE_JAVA;

/**
 * 17. STACK AND HEAP MEMORY (6 Examples: Easy to Hard)
 * Stack: stores local primitives, method call frames, and object references.
 * Heap: stores actual objects and instance variables.
 */
class Box {
    int size; // Stored in Heap inside the Box object
    Box(int size) { this.size = size; }
}

public class P17_StackAndHeap {

    // Ex1 (Easy): Local primitives live in Stack
    static void stackPrimitives() {
        int a = 10; // Stack frame of stackPrimitives()
        int b = a;  // Copy of value 10
        b = 20;     // Changing b does NOT affect a
        System.out.println("Ex1 (Stack primitives): a=" + a + ", b=" + b);
    }

    // Ex2 (Easy): Object created in Heap, reference stored in Stack
    static void heapObject() {
        Box box1 = new Box(50); // 'box1' reference on Stack, Box(50) on Heap
        System.out.println("Ex2 (Heap object): box1.size=" + box1.size);
    }

    // Ex3 (Medium): Two Stack references pointing to the SAME Heap object
    static void sharedReference() {
        Box b1 = new Box(10);
        Box b2 = b1; // Copies reference, NOT the Heap object
        b2.size = 99;
        System.out.println("Ex3 (Shared Heap ref): b1.size=" + b1.size + ", b2.size=" + b2.size);
    }

    // Ex4 (Medium): Pass-by-Value with Object Reference
    static void modifyBox(Box ref) {
        ref.size = 200; // Modifies the Heap object
    }

    // Ex5 (Hard): Reassigning reference inside method does NOT change caller's reference
    static void reassignBox(Box ref) {
        ref = new Box(999); // Points local 'ref' to a NEW Heap object
        System.out.println("Ex5 (Inside method): ref.size=" + ref.size);
    }

    // Ex6 (Hard): Call Stack frames & Garbage Collection eligibility
    static int levelTwo(int n) {
        int local = n * 2; // Pushed on top of main -> levelOne -> levelTwo
        return local;      // Frame popped when method returns
    }

    static int levelOne(int n) {
        Box temp = new Box(n); // Eligible for GC after levelOne finishes
        return levelTwo(temp.size);
    }

    public static void main(String[] args) {
        stackPrimitives();
        heapObject();
        sharedReference();

        Box myBox = new Box(30);
        modifyBox(myBox);
        System.out.println("Ex4 (After modifyBox): myBox.size=" + myBox.size);

        reassignBox(myBox);
        System.out.println("Ex5 (After reassignBox): myBox.size=" + myBox.size + " (unchanged!)");

        int finalVal = levelOne(15);
        System.out.println("Ex6 (Call stack result): " + finalVal);
    }
}
