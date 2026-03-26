import java.util.Scanner;
import java.util.Random;

class GameV1 {
    private int randomNumber;
    private static final int MAX_ATTEMPTS = 5;
    private int currentAttempts;
    private boolean isOver;
    private boolean isWinner;


    GameV1() {
        this.randomNumber = new Random().nextInt(100) + 1; // 1 to 100
        this.currentAttempts = 0;
        this.isOver = false;
        this.isWinner = false;
    }

    void checkGuess(int guess) {
        currentAttempts++;

        if (hasAttemptsRemaining()) {
            isOver = true;
            isWinner = false;
        }

        if (guess < randomNumber) {
            System.out.println("The number is higher");
        }
        else if (guess > randomNumber) {
            System.out.println("The number is lower");
        }
        else {
            System.out.println("Correct number");
            this.isWinner = true;
            this.isOver = true;
        }
    }

    boolean hasAttemptsRemaining() {
        return (this.isOver || this.currentAttempts == this.MAX_ATTEMPTS);
    }

    void end() {
        if (isWinner) {
            System.out.printf("You made the correct guess in %d attempts!", this.currentAttempts);
        }
        else {
            System.out.print("You are out of chances!");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GameV1 game = new GameV1();
        while (!game.hasAttemptsRemaining()) {
            int guess = sc.nextInt();
            game.checkGuess(guess);
        }
        game.end();
    }
}
