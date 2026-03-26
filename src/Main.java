import java.util.Random;
import java.util.Scanner;

class Game {
    private int number;
    private static final int MAX_ATTEMPTS = 5;
    private int numberOfAttempts;
    private boolean isWinner = false;

    static {
        System.out.printf("Welcome to The Game\nYou have %d attempts to guess the correct number\n", MAX_ATTEMPTS);
        System.out.println("The Game BEGINS!!!");
    }

    Game() {
        Random random = new Random();
        this.number = random.nextInt(1, 101);
//        this.number = 50;
        this.numberOfAttempts = 0;
    }

    boolean gameWon() {
        return isWinner;
    }

    void makeGuess(int guess) {
        numberOfAttempts++;
        if (guess == this.number) {
            isWinner = true;
        }
        else if (guess < this.number) {
            System.out.println("The number is higher");
        }
        else {
            System.out.println("The number is lower");
        }
    }

    boolean hasAttemptsRemaining() {
        return (numberOfAttempts < MAX_ATTEMPTS);
    }

    void end() {
        if (this.isWinner) {
            System.out.print("You won!");
        }
        else {
            System.out.print("Better luck next time!");
        }
    }

    int getRemainingAttempts () {
        return MAX_ATTEMPTS - numberOfAttempts;
    }
}

public class Main {
     static void main() {
        Scanner sc = new Scanner(System.in);
        Game game = new Game();
        while (game.hasAttemptsRemaining() && !game.gameWon()) {
            System.out.printf("You have %d attempts left!\n",game.getRemainingAttempts());
            System.out.print("Guess: ");
            int guess = sc.nextInt();
            game.makeGuess(guess);
        }
        game.end();
    }
}
