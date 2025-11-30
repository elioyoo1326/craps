import java.util.Random;
import java.util.Scanner;

public class Ass02_Craps {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Random rnd = new Random();

        String playAgain = "Y";

        while (playAgain.equalsIgnoreCase("Y")) {

            int die1 = rnd.nextInt(6) + 1;
            int die2 = rnd.nextInt(6) + 1;
            int sum = die1 + die2;

            System.out.println("First roll:");
            System.out.println("Die 1: " + die1 + "  Die 2: " + die2 + "  Sum: " + sum);

            if (sum == 2 || sum == 3 || sum == 12) {
                System.out.println("You CRAPPED OUT! You lose.");
            } else if (sum == 7 || sum == 11) {
                System.out.println("You rolled a NATURAL! You win!");
            } else {
                int point = sum;
                System.out.println("Point is set to: " + point);
                System.out.println("Now rolling to try to make the point...");

                boolean done = false;

                while (!done) {
                    die1 = rnd.nextInt(6) + 1;
                    die2 = rnd.nextInt(6) + 1;
                    sum = die1 + die2;

                    System.out.println("Roll:");
                    System.out.println("Die 1: " + die1 + "  Die 2: " + die2 + "  Sum: " + sum);

                    if (sum == point) {
                        System.out.println("Made the POINT! You win!");
                        done = true;
                    } else if (sum == 7) {
                        System.out.println("Got a SEVEN. You lose.");
                        done = true;
                    } else {
                        System.out.println("Trying for point...");
                    }
                }
            }

            System.out.print("\nPlay again? (Y/N): ");
            playAgain = in.nextLine();
            System.out.println();
        }

        System.out.println("Thanks for playing Craps!");
    }
}
