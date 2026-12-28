import java.util.Scanner;

// Practical 5: Convert meters to feet
public class p5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter distance in meters: ");
        double meters = sc.nextDouble();

        double feet = meters * 3.28084;
        System.out.println(meters + " meters = " + feet + " feet");
        sc.close();
    }
}
