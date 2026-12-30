package Task1_Number_Game;


import java.util.Random;
import java.util.Scanner;

    public class NumberGame {

        public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);
            Random random = new Random();

            int totalScore = 0;
            int roundsWon = 0;
            String playAgain;

            System.out.println("================================");
            System.out.println("       WELCOME TO NUMBER GAME");
            System.out.println("================================");

            do {

                int targetNumber = random.nextInt(100) + 1;
                int attempts = 7;
                boolean guessedCorrectly = false;

                System.out.println("\nGuess a number between 1 and 100.");
                System.out.println("You have " + attempts + " attempts.");

                for (int i = 1; i <= attempts; i++) {

                    System.out.print("\nAttempt " + i + ": ");

                    if (!scanner.hasNextInt()) {
                        System.out.println("Please enter a valid integer.");
                        scanner.next();
                        i--;
                        continue;
                    }

                    int guess = scanner.nextInt();

                    if (guess < 1 || guess > 100) {
                        System.out.println("Enter a number between 1 and 100.");
                        i--;
                        continue;
                    }

                    if (guess == targetNumber) {
                        System.out.println("Correct! You guessed the number.");
                        guessedCorrectly = true;
                        roundsWon++;

                        int points = (attempts - i + 1) * 10;
                        totalScore += points;

                        System.out.println("Points earned: " + points);
                        break;

                    } else if (guess < targetNumber) {
                        System.out.println("Too low! Try a higher number.");

                    } else {
                        System.out.println("Too high! Try a lower number.");
                    }

                    System.out.println("Attempts remaining: " + (attempts - i));
                }

                if (!guessedCorrectly) {
                    System.out.println("\nYou have used all your attempts!");
                    System.out.println("The correct number was: " + targetNumber);
                }

                System.out.print("\nWould you like to play another round? (yes/no): ");
                playAgain = scanner.next();

            } while (playAgain.equalsIgnoreCase("yes"));

            System.out.println("\n================================");
            System.out.println("           GAME SUMMARY");
            System.out.println("================================");
            System.out.println("Rounds won: " + roundsWon);
            System.out.println("Total score: " + totalScore);
            System.out.println("Thanks for playing!");

            scanner.close();
        }
    }


