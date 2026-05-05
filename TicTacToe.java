import java.util.Random;

public class TossDecide {

    public static void main(String[] args) {

        Random rand = new Random();

        // Randomly pick who starts: 0 or 1
        int toss = rand.nextInt(2); // 0 or 1

        String firstPlayer;
        char firstSymbol;
        String secondPlayer;
        char secondSymbol;

        if (toss == 0) {
            firstPlayer = "Player";
            firstSymbol = 'X';
            secondPlayer = "Computer";
            secondSymbol = 'O';
        } else {
            firstPlayer = "Computer";
            firstSymbol = 'O';
            secondPlayer = "Player";
            secondSymbol = 'X';
        }

        System.out.println("Toss result: " + (toss == 0 ? "Player starts" : "Computer starts"));
        System.out.println(firstPlayer + " is '" + firstSymbol + "'");
        System.out.println(secondPlayer + " is '" + secondSymbol + "'");

        // Store for game logic
        // Example: currentTurn = firstPlayer
    }
}