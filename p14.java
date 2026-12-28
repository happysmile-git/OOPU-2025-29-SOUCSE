import java.util.Scanner;

// Practical 14: Find area of circle and rectangle using method overloading
public class p14 {
    static double area(double radius) {
        return Math.PI * radius * radius;
    }

    static double area(double length, double breadth) {
        return length * breadth;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius of circle: ");
        double r = sc.nextDouble();
        System.out.println("Area of Circle = " + area(r));

        System.out.print("Enter length of rectangle: ");
        double l = sc.nextDouble();
        System.out.print("Enter breadth of rectangle: ");
        double b = sc.nextDouble();
        System.out.println("Area of Rectangle = " + area(l, b));

        sc.close();
    }
}
