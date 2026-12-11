import java.util.Scanner;

/**
 * The first problem for the week 9 lab.
 *
 * @author AuthorName <authoremail>
 */
public class Problem1 {

    /**
     * Given a word, prints some stats about it.
     *
     * @param input the input word
     */
    public static void wordStats(String input) {
        for (int i = 1; i <= input.length(); i++) {
            System.out.printf("The %dth character that is %.2f of the way through %s is %c.%n", i, (double) i / input.length(), input, input.charAt(i - 1));
        }
    }
    
    /**
     * The main method for the program.
     *
     * @param args unused optional arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = scanner.next();
        wordStats(word);
        scanner.close();
    }
}
