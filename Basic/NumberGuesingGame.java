
import java.util.Scanner;

public class NumberGuesingGame {
    
    public static void guessingNumberGame(){
        Scanner sc = new Scanner(System.in);
        int number = 1 + (int)(100 * Math.random());
        int K = 5;

          System.out.println(
            "A number is chosen between 1 and 100.");
        System.out.println(
            "You have " + K
            + " attempts to guess the correct number.");

            for(int i=0;i<K;i++){
                System.out.println(
                    "Guess the number:");
                int guess = sc.nextInt();

                if (number == guess) {
                    System.out.println(
                        "Congratulations!"
                        + " You guessed the number.");
                    break;
                }
                else if (number > guess
                         && i != K - 1) {
                    System.out.println(
                        "The number is "
                        + "greater than " + guess);
                }
                else if (number < guess
                         && i != K - 1) {
                    System.out.println(
                        "The number is"
                        + " less than " + guess);
                }
            }

    }

    public static void main(String[] args) {
        guessingNumberGame();
    }
}