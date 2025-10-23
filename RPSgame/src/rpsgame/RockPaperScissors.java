package rpsgame;
import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {

    // constant vars
    private static final int rock = 1;
    private static final int paper = 2;
    private static final int scis = 3;

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Random rand = new Random();

        boolean playAgain = true;

        System.out.println("=== Welcome to Rock, Paper, Scissors! ===");

        while (playAgain) {
            // players move
            int playerMove = getPlayerMove(scan);
            int computerMove = rand.nextInt(3) + 1;

            // choice display
            System.out.println("You chose: " + moveToString(playerMove));
            System.out.println("Computer chose: " + moveToString(computerMove));

            // find winner
            determineWinner(playerMove, computerMove);

            // asks to play again
            String response;
            while (true) {
                System.out.print("Play again? (yes/no): ");
                response = scan.next().toLowerCase();

                if (response.equals("yes") || response.equals("no")) {
                    break; //
                } else {
                    System.out.println("Invalid response! Please type 'yes' or 'no'.");
                }
            }

            playAgain = response.equals("yes");
            System.out.println();
        }

        System.out.println("Thanks for playing!");
        scan.close();
    }

    //method for players move
    private static int getPlayerMove(Scanner sc) {
        System.out.println("Enter your move: (1) Rock, (2) Paper, (3) Scissors");
        int move = sc.nextInt();
        while (move < 1 || move > 3) {
            System.out.print("Invalid choice! Try again: ");
            move = sc.nextInt();
        }
        return move;
    }

    //convret number to name
    private static String moveToString(int move) {
        switch (move) {
            case rock: return "Rock";
            case paper: return "Paper";
            case scis: return "Scissors";
            default: return "Unknown";
        }
    }

    // method to find winner
    private static void determineWinner(int player, int computer) {
        if (player == computer) {
            System.out.println("It's a tie!");
        } else if ((player == rock && computer == scis) ||
                   (player == paper && computer == rock) ||
                   (player == scis && computer == paper)) {
            System.out.println("You win!");
        } else {
            System.out.println("Computer wins!");
        }
    }
}