import java.util.Scanner;

class p2 {
	public static void main(String []args) 
		{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your rupees: ");
		double ru = sc.nextDouble();
		double dl = ru / 70;
		System.out.println("converted rupees in doller is = " + dl);
		sc.close();
	}
}