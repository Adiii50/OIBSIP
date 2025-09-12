package program;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Random rand = new Random();

		int startNumber = 1;
		int endNumber = 100;
		int attempts = 7;
		int score = 0;

		System.out.println("Welcome to number guessing game!");
		System.out.println("piked on number between " + startNumber + " to " + endNumber);
		System.out.println("you have " + attempts + " to guess number!");

		int numberToGuess = rand.nextInt(endNumber - startNumber + 1) + startNumber;
		boolean won = false;

		for (int attempt = 1; attempt <= attempts; attempt++) {
			System.out.print("\nAttempt " + attempt + ": Enter your guess → ");
			int guess = sc.nextInt();

			if (guess == numberToGuess) {
				System.out.println("Congratulations! You guessed the number in " + attempt + " attempts.");
				 score = (attempts - attempt + 1) * 10; 
				won = true;
				break;
			} else if (guess < numberToGuess) {
				System.out.println("to low! try again.");
			} else {
				System.out.println("to high! try again.");
			}
		}
		if (!won) {
            System.out.println("\n❌ You've used all attempts! The number was: " + numberToGuess);
        }

        System.out.println("🏆 Your score: " + score);
        sc.close();

	}

}
