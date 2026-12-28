import java.util.Random;

// Practical 12: Generate a vehicle plate number (3 uppercase letters + 4 digits)
public class p12 {
    public static void main(String[] args) {
        Random rand = new Random();

        String plate = "";
        for (int i = 0; i < 3; i++) {
            char letter = (char) ('A' + rand.nextInt(26));
            plate = plate + letter;
        }
        for (int i = 0; i < 4; i++) {
            int digit = rand.nextInt(10);
            plate = plate + digit;
        }

        System.out.println("Generated Vehicle Plate Number: " + plate);
    }
}
