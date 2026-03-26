import java.util.Random;
import java.util.Scanner;

class Game {
    private int number;
    private final int MAX_ATTEMPTS = 5;
    private int numberOfAttempts;
    private boolean isWinner = false;

    Game() {
        Random random = new Random();
//        this.number = random.nextInt(1, 101);
        this.number = 50;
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
            System.out.print("You lose");
        }
    }
}

public class Main {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        Game game = new Game();
        while (game.hasAttemptsRemaining() && !game.gameWon()) {
            int guess = sc.nextInt();
            game.makeGuess(guess);
        }
        game.end();
    }
}
