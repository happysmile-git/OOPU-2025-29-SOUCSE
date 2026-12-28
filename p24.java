import java.util.ArrayList;
import java.util.HashMap;

// Practical 24: Represent the Collection concept (ArrayList and HashMap)
public class p24 {
    public static void main(String[] args) {
        // 1. ArrayList example
        ArrayList<String> subjects = new ArrayList<String>();
        subjects.add("OOPU");
        subjects.add("DBMS");
        subjects.add("Operating Systems");
        subjects.add("Computer Networks");

        System.out.println("Subjects List: " + subjects);
        subjects.remove("DBMS");
        System.out.println("After removing DBMS: " + subjects);
        System.out.println("Total subjects: " + subjects.size());

        System.out.println("\nIterating ArrayList:");
        for (String sub : subjects) {
            System.out.println("- " + sub);
        }

        // 2. HashMap example
        HashMap<Integer, String> students = new HashMap<Integer, String>();
        students.put(101, "Aarav");
        students.put(102, "Diya");
        students.put(103, "Vikas");

        System.out.println("\nStudents HashMap: " + students);
        System.out.println("Student with Roll No 102: " + students.get(102));
    }
}
