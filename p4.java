// Practical 4: Solve 2x2 linear equations using Cramer's rule
public class p4 {
    public static void main(String[] args) {
        double a = 3.4, b = 50.2, e = 44.5;
        double c = 2.1, d = 0.55, f = 5.9;

        double x = (e * d - b * f) / (a * d - b * c);
        double y = (a * f - e * c) / (a * d - b * c);

        System.out.println("x = " + x);
        System.out.println("y = " + y);
    }
}
