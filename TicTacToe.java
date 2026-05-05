import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    private static char[][] board = new char[3][3];
    private static char playerSymbol;
    private static char computerSymbol;
    private static boolean isPlayerTurn;

    public static void main(String[] args) {

        initializeBoard();      // UC1
        tossToDecide();         // UC2
        displayBoard();

        Scanner scanner = new Scanner(System.in);

        // Only demonstrating one move (as per UC1–UC4 scope)
        if (isPlayerTurn) {
            System.out.println("Player's Turn");
            int slot = getUserSlot(scanner);        // UC3
            int[] rc = convertSlotToIndex(slot);    // UC4
            placeMove(rc[0], rc[1], playerSymbol);
        } else {
            System.out.println("Computer's Turn");
            Random rand = new Random();
            int slot = rand.nextInt(9) + 1;
            int[] rc = convertSlotToIndex(slot);
            placeMove(rc[0], rc[1], computerSymbol);
        }

        displayBoard();
        scanner.close();
    }

    // UC1 – Initialize board
    public static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    // UC1 – Display board
    public static void displayBoard() {
        System.out.println("\nCurrent Board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // UC2 – Toss to decide first player
    public static void tossToDecide() {
        Random rand = new Random();
        int toss = rand.nextInt(2);

        if (toss == 0) {
            isPlayerTurn = true;
            playerSymbol = 'X';
            computerSymbol = 'O';
            System.out.println("Player starts with X");
        } else {
            isPlayerTurn = false;
            playerSymbol = 'O';
            computerSymbol = 'X';
            System.out.println("Computer starts with X");
        }
    }

    // UC3 – Get user slot input
    public static int getUserSlot(Scanner scanner) {
        int slot;
        while (true) {
            System.out.print("Enter slot number (1-9): ");
            if (scanner.hasNextInt()) {
                slot = scanner.nextInt();
                if (slot >= 1 && slot <= 9) {
                    return slot;
                }
            } else {
                scanner.next();
            }
            System.out.println("Invalid input. Try again.");
        }
    }

    // UC4 – Convert slot to row & column
    public static int[] convertSlotToIndex(int slot) {
        int index = slot - 1;
        int row = index / 3;
        int col = index % 3;
        return new int[]{row, col};
    }

    // UC4 – Place move on board
    public static void placeMove(int row, int col, char symbol) {
        if (board[row][col] == '-') {
            board[row][col] = symbol;
        } else {
            System.out.println("Cell already occupied!");
        }
    }
}