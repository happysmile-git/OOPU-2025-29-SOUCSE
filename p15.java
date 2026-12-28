import java.util.Scanner;

// Practical 15: Find volume of rectangular box and cube using constructor overloading
class Box {
    double width, height, depth;

    // Constructor for cube
    Box(double side) {
        width = side;
        height = side;
        depth = side;
    }

    // Constructor for rectangular box
    Box(double w, double h, double d) {
        width = w;
        height = h;
        depth = d;
    }

    double volume() {
        return width * height * depth;
    }
}

public class p15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side of cube: ");
        double side = sc.nextDouble();
        Box cube = new Box(side);
        System.out.println("Volume of Cube = " + cube.volume());

        System.out.print("Enter width, height and depth of rectangular box: ");
        double w = sc.nextDouble();
        double h = sc.nextDouble();
        double d = sc.nextDouble();
        Box rectBox = new Box(w, h, d);
        System.out.println("Volume of Rectangular Box = " + rectBox.volume());

        sc.close();
    }
}
