import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// Practical 23: Refined Student Manager using BufferedReader and BufferedWriter
public class p23 {
    static class Student {
        int rollNo;
        String name;
        double marks;

        Student(int rollNo, String name, double marks) {
            this.rollNo = rollNo;
            this.name = name;
            this.marks = marks;
        }

        String toFileLine() {
            return rollNo + "," + name + "," + marks;
        }

        void display() {
            System.out.println("Roll No: " + rollNo + " | Name: " + name + " | Marks: " + marks);
        }
    }

    static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Student Manager (Buffered Stream) ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by Roll No");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter Roll No: ");
                int roll = sc.nextInt();
                sc.nextLine(); // consume newline
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Marks: ");
                double marks = sc.nextDouble();

                Student s = new Student(roll, name, marks);
                try {
                    BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true));
                    bw.write(s.toFileLine());
                    bw.newLine();
                    bw.close();
                    System.out.println("Student saved successfully!");
                } catch (IOException e) {
                    System.out.println("Error writing file: " + e.getMessage());
                }
            } else if (choice == 2) {
                displayStudents(-1);
            } else if (choice == 3) {
                System.out.print("Enter Roll No to search: ");
                int searchRoll = sc.nextInt();
                displayStudents(searchRoll);
            } else if (choice == 4) {
                System.out.println("Exiting...");
            } else {
                System.out.println("Invalid choice!");
            }
        } while (choice != 4);

        sc.close();
    }

    static void displayStudents(int searchRoll) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",");
                int roll = Integer.parseInt(parts[0]);
                String name = parts[1];
                double marks = Double.parseDouble(parts[2]);

                Student s = new Student(roll, name, marks);
                if (searchRoll == -1 || s.rollNo == searchRoll) {
                    s.display();
                    found = true;
                }
            }
            br.close();

            if (!found) {
                if (searchRoll == -1) {
                    System.out.println("No student records found.");
                } else {
                    System.out.println("Student with Roll No " + searchRoll + " not found.");
                }
            }
        } catch (IOException e) {
            System.out.println("No records file found yet. Please add a student first.");
        }
    }
}
