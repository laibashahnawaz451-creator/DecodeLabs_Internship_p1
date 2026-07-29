import java.util.Random;
import java.util.Scanner;

public class GuessTheNumberGame {

    
    int guessNumber(Scanner sc) {
        System.out.print("Guess the number: ");
        return sc.nextInt();
    }

    public static void main(String[] args) {
        GuessTheNumberGame game = new GuessTheNumberGame();
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);

        int randomNum = rand.nextInt(100) + 1;

        try {
            int userGuess = game.guessNumber(sc);

            
            if (userGuess < randomNum) {
                System.out.println("Your guess is too low.");
            } else if (userGuess > randomNum) {
                System.out.println("Your guess is too high.");
            } else {
                System.out.println("You guessed the right number!");
            }

            
            while (userGuess != randomNum) {
                userGuess = game.guessNumber(sc);

                if (userGuess < randomNum) {
                    System.out.println("Your guess is too low.");
                } else if (userGuess > randomNum) {
                    System.out.println("Your guess is too high.");
                } else {
                    System.out.println("You guessed the right number!");
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e);
        } finally {
            sc.close(); 
        }
    }
}
