import java.util.Scanner;

// Practical 6: Count words that start with a capital letter
public class p6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String line = sc.nextLine().trim();

        int count = 0;
        if (!line.isEmpty()) {
            String[] words = line.split("\\s+");
            for (int i = 0; i < words.length; i++) {
                char firstChar = words[i].charAt(0);
                if (firstChar >= 'A' && firstChar <= 'Z') {
                    count++;
                }
            }
        }

        System.out.println("Words starting with capital letters = " + count);
        sc.close();
    }
}
