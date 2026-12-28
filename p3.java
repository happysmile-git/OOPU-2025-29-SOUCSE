import java.util.Scanner;

public class p3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double s1, s2, s3, s4, s5, s6, total;
        System.out.print("Enter s1: ");
        s1 = sc.nextDouble();
        System.out.print("Enter s2: ");
        s2 = sc.nextDouble();
        System.out.print("Enter s3: ");
        s3 = sc.nextDouble();
        System.out.print("Enter s4: ");
        s4 = sc.nextDouble();
        System.out.print("Enter s5: ");
        s5 = sc.nextDouble();
        System.out.print("Enter s6: ");
        s6 = sc.nextDouble();
        total = s1 + s2 + s3 + s4 + s5 + s6;
        System.out.println(total + " is the total value");
        System.out.println((total / 600 * 100) + "is the percentage");
        sc.close();
    }
}