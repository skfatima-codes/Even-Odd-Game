import java.util.Scanner;

public class EvenOddGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String choice;

        System.out.println("Welcome to the Even-Odd Game!");

        do {
            System.out.print("Enter a number: ");
            int number = input.nextInt();

            // Even-Odd check using modulus operator
            if (number % 2 == 0) {
                System.out.println("Result: The number " + number + " is EVEN ✅");
            } else {
                System.out.println("Result: The number " + number + " is ODD 🔵");
            }

            // Ask to play again
            System.out.print("Do you want to play again? (yes/no): ");
            choice = input.next().toLowerCase();

        } while (choice.equals("yes"));

        System.out.println("Thanks for playing!");
        input.close();
    }
}
