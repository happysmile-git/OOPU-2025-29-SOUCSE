import java.util.Scanner;

// Practical 10: Find string length and print second half of the string
public class p10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int len = str.length();
        System.out.println("Length of string = " + len);
        System.out.println("Second half of string = " + str.substring(len / 2));
        sc.close();
    }
}
