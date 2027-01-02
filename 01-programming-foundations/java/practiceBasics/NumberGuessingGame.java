/*
===== NUMBER GUESSING GAME =====

I have selected a number between 1 and 100.
You have 7 attempts to guess it.

Enter your guess: 50

Too low! Try a higher number.
Attempts remaining: 6

Enter your guess: 75

Too high! Try a lower number.
Attempts remaining: 5

Enter your guess: 63

Too low! Try a higher number.
Attempts remaining: 4

Enter your guess: 68

Congratulations! You guessed correctly.
Correct Number: 68
Attempts Used: 4

=================================

Do you want to play again? (Y/N): N

Thank you for playing!
Game terminated.
*/

package practiceBasics;

import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        final int MAX_ATTEMPTS = 7;

        // Main game loop
        while (true) {

            // Generate a random number between 1 and 100
            int randomNumber = (int) (Math.random() * 100) + 1;

            int attemptsUsed = 0;
            boolean guessedCorrectly = false;

            System.out.println("\n===== NUMBER GUESSING GAME =====");
            System.out.println("I have selected a number between 1 and 100.");
            System.out.println("You have " + MAX_ATTEMPTS + " attempts to guess it.");

            // Guessing loop
            while (attemptsUsed < MAX_ATTEMPTS) {

                System.out.print("\nEnter your guess: ");

                // Validate numeric input
                if (!input.hasNextInt()) {
                    System.out.println("Invalid input! Please enter an integer.");
                    input.next();
                    continue;
                }

                int guess = input.nextInt();

                // Validate guess range
                if (guess < 1 || guess > 100) {
                    System.out.println("Invalid guess! Enter a number between 1 and 100.");
                    continue;
                }

                // Count only valid guesses
                attemptsUsed++;

                // Compare user's guess with random number
                if (guess == randomNumber) {

                    System.out.println("\nCongratulations! You guessed correctly!");
                    System.out.println("Correct Number: " + randomNumber);
                    System.out.println("Attempts Used: " + attemptsUsed);

                    guessedCorrectly = true;
                    break;

                } else if (guess < randomNumber) {

                    System.out.println("Too low! Try a higher number.");

                } else {

                    System.out.println("Too high! Try a lower number.");
                }

                System.out.println("Attempts remaining: " +
                        (MAX_ATTEMPTS - attemptsUsed));
            }

            // Display losing message
            if (!guessedCorrectly) {

                System.out.println("\nGame Over! You have used all 7 attempts.");
                System.out.println("The correct number was: " + randomNumber);
            }

            System.out.println("\n================================");

            // Ask whether the user wants to play again
            String choice;

            do {

                System.out.print("Do you want to play again? (Y/N): ");
                choice = input.next();

                if (!choice.equalsIgnoreCase("Y") &&
                        !choice.equalsIgnoreCase("N")) {

                    System.out.println("Invalid choice! Please enter Y or N.");
                }

            } while (!choice.equalsIgnoreCase("Y") &&
                    !choice.equalsIgnoreCase("N"));

            // Exit application
            if (choice.equalsIgnoreCase("N")) {

                System.out.println("\nThank you for playing 😊");
                System.out.println("Game terminated 🫡");
                break;
            }
        }

        input.close();
    }
}
