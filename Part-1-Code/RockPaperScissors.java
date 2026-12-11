import java.util.Random;
import java.util.Scanner;

/**
 * Simulates a game of Rock, Paper, Scissors between the user and the computer.
 *
 * @author Isaiah Boerema <idboerem@mtu.edu>
 * @author Partner Name <partneruserid@mtu.edu>
 * @date 11/18/2026
 */
public class RockPaperScissors {

    /**
     *
     * @return true if the user wins, false if the user loses.
     */
    public boolean rockPaperScissors() {
        String[] choices = {"rock", "paper", "scissors"};
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        while (true) {
            System.out.print("Enter rock, paper, or scissors: ");
            String userChoice = scanner.nextLine().toLowerCase();

            // Pick a random index (0, 1, or 2) and get the matching word from the array
            int randomIndex = random.nextInt(3);
            String computerChoice = choices[randomIndex];

            System.out.println("Computer chose: " + computerChoice);

            // Check for a tie, win, or loss
            if (userChoice.equals(computerChoice)) {
                System.out.println("It's a tie! Play again.");
            } else if (
                (userChoice.equals("rock") && computerChoice.equals("scissors")) ||
                (userChoice.equals("paper") && computerChoice.equals("rock")) ||
                (userChoice.equals("scissors") && computerChoice.equals("paper"))
            ) {
                return true;
            } else if (
                userChoice.equals("rock") ||
                userChoice.equals("paper") ||
                userChoice.equals("scissors")
            ) {
                return false;
            } else {
                System.out.println("Invalid choice. Please enter rock, paper, or scissors.");
            }
        }
    }

    /**
     * Creates a RockPaperScissors object, runs the game, and prints the result.
     *
     * @param args command-line arguments (not used).
     */
    public static void main(String[] args) {
        RockPaperScissors runner = new RockPaperScissors();
        if (runner.rockPaperScissors()) {
            System.out.println("You win!");
        } else {
            System.out.println("You lost.");
        }
    }
}