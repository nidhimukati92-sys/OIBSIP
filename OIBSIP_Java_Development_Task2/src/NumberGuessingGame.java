
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        int highScore = 0;
        String playAgain;

        System.out.println("================================");
        System.out.println("     NUMBER GUESSING GAME");
        System.out.println("================================");

        do {

           System.out.println("\nSelect Difficulty:");
           System.out.println("1. Easy (10 attempts)");
           System.out.println("2. Medium (7 attempts)");
           System.out.println("3. Hard (5 attempts)");

           System.out.print("Enter your choice: ");
           int choice = sc.nextInt();

           int attempts;

       switch (choice) {
    case 1:
        attempts = 10;
        break;
    case 3:
        attempts = 5;
        break;
    default:
        attempts = 7;
        System.out.println("Medium difficulty selected.");
}

           int number = random.nextInt(100) + 1;
            boolean guessed = false;

            System.out.println("\nGuess a number between 1 and 100.");
            System.out.println("You have 7 attempts.");

            for (int i = 1; i <= attempts; i++) {

                System.out.print("\nAttempt " + i + ": ");
                int guess = sc.nextInt();

                if (guess < 1 || guess > 100) {
                    System.out.println("Enter a number between 1 and 100.");
                    i--;
                    continue;
                }

                if (guess == number) {
                    System.out.println("Correct! You guessed the number.");
                    score++;
                    guessed = true;
                    break;
                } 
                else if (guess < number) {
                    System.out.println("Too Low! Try a higher number.");
                } 
                else {
                    System.out.println("Too High! Try a lower number.");
                }

                System.out.println("Attempts remaining: "
                        + (attempts - i));
            }

            if (!guessed) {
                System.out.println("\nYou Lost!");
                System.out.println("The correct number was: " + number);
            }
            System.out.println("High Score:" + highScore);

            System.out.println("\nYour Score: " + score);
            if(score>highScore){
                highScore=score;
            }

            System.out.print("\nDo you want to play again? (yes/no): ");
            playAgain = sc.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("\n================================");
        System.out.println("       THANK YOU FOR PLAYING!");
        System.out.println("Final Score: " + score);
        System.out.println("================================");

        sc.close();
    }
}