import java.util.Scanner;

// Practical 16: Design a class to find factorial of a number using recursion
class FactorialCalculator {
    long factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
}

public class p16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            FactorialCalculator fc = new FactorialCalculator();
            long result = fc.factorial(num);
            System.out.println("Factorial of " + num + " = " + result);
        }
        sc.close();
    }
}
