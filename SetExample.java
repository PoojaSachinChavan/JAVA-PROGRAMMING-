import java.util.*;

public class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String toString() {
        return id + " - " + name;
    }

    // For TreeSet sorting (by id)
    public int compareTo(Student s) {
        return this.id - s.id;
    }
}

public class SetExample {
    public static void main(String[] args) {

        // Creating 5 student objects
        Student s1 = new Student(3, "Pooja");
        Student s2 = new Student(1, "Rahul");
        Student s3 = new Student(5, "Anita");
        Student s4 = new Student(2, "Vikram");
        Student s5 = new Student(4, "Sneha");

        // 1. HashSet (no order)
        Set<Student> hashSet = new HashSet<>();
        hashSet.add(s1);
        hashSet.add(s2);
        hashSet.add(s3);
        hashSet.add(s4);
        hashSet.add(s5);

        System.out.println("HashSet:");
        for (Student s : hashSet) {
            System.out.println(s);
        }

        // 2. LinkedHashSet (insertion order)
        Set<Student> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add(s1);
        linkedHashSet.add(s2);
        linkedHashSet.add(s3);
        linkedHashSet.add(s4);
        linkedHashSet.add(s5);

        System.out.println("\nLinkedHashSet:");
        for (Student s : linkedHashSet) {
            System.out.println(s);
        }

        // 3. TreeSet (sorted order)
        Set<Student> treeSet = new TreeSet<>();
        treeSet.add(s1);
        treeSet.add(s2);
        treeSet.add(s3);
        treeSet.add(s4);
        treeSet.add(s5);

        System.out.println("\nTreeSet (Sorted by ID):");
        for (Student s : treeSet) {
            System.out.println(s);
        }
    }
}
