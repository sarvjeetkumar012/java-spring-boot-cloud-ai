package CORE_JAVA;

import java.util.Objects;

/**
 * 37. OBJECT CLASS (java.lang.Object) (5 Examples: Easy to Hard)
 * Every class in Java implicitly extends java.lang.Object.
 */

// Ex1 (Easy) & Ex2 (Medium): Overriding toString(), equals(), and hashCode()
class BookItem implements Cloneable {
    private String isbn;
    private String title;

    BookItem(String isbn, String title) {
        this.isbn = isbn;
        this.title = title;
    }

    // Ex1: Custom string representation
    @Override
    public String toString() {
        return "BookItem{isbn='" + isbn + "', title='" + title + "'}";
    }

    // Ex2: Logical equality (equals + hashCode contract)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof BookItem other)) return false;
        return Objects.equals(isbn, other.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    // Ex4 (Hard): Cloning via Object.clone()
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

public class P37_ObjectClass {

    // Ex5 (Hard): Object as universal supertype accepting any object
    static void inspectObject(Object obj) {
        System.out.println("Ex5: Type=" + obj.getClass().getSimpleName() + ", Value=" + obj.toString());
    }

    public static void main(String[] args) throws CloneNotSupportedException {
        // Ex1: toString()
        BookItem b1 = new BookItem("978-0134685991", "Effective Java");
        System.out.println("Ex1 (toString): " + b1);

        // Ex2: equals() and hashCode()
        BookItem b2 = new BookItem("978-0134685991", "Effective Java 3rd Ed");
        System.out.println("Ex2 (equals): " + b1.equals(b2));
        System.out.println("Ex2 (same hashCode): " + (b1.hashCode() == b2.hashCode()));

        // Ex3 (Medium): getClass() runtime class inspection
        Class<?> clazz = b1.getClass();
        System.out.println("Ex3 (getClass): fullName=" + clazz.getName()
                + ", superClass=" + clazz.getSuperclass().getSimpleName());

        // Ex4 (Hard): clone() creating an independent copy
        BookItem cloned = (BookItem) b1.clone();
        cloned.setTitle("Cloned Book");
        System.out.println("Ex4 (Original): " + b1);
        System.out.println("Ex4 (Cloned):   " + cloned);

        // Ex5: Universal Object reference
        inspectObject("Hello Object");
        inspectObject(12345);
        inspectObject(b1);
    }
}
