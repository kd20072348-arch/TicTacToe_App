import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    private static char[][] board = new char[3][3];
    private static char playerSymbol;
    private static char computerSymbol;
    private static boolean isPlayerTurn;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        initializeBoard();      // UC1
        tossToDecide();         // UC2
        displayBoard();         // UC1

        if (isPlayerTurn) {
            System.out.println("Player's Turn");
            playerMove(scanner);
        } else {
            System.out.println("Computer's Turn");
            computerMove();
        }

        displayBoard();
        scanner.close();
    }

    // ================= UC1 =================
    public static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    public static void displayBoard() {
        System.out.println("\nCurrent Board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // ================= UC2 =================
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

    // ================= UC3 + UC4 + UC5 =================
    public static void playerMove(Scanner scanner) {
        while (true) {
            int slot = getUserSlot(scanner);              // UC3
            int[] rc = convertSlotToIndex(slot);          // UC4

            if (isValidMove(rc[0], rc[1])) {              // UC5
                placeMove(rc[0], rc[1], playerSymbol);
                break;
            } else {
                System.out.println("Try another slot.");
            }
        }
    }

    public static void computerMove() {
        Random rand = new Random();
        while (true) {
            int slot = rand.nextInt(9) + 1;
            int[] rc = convertSlotToIndex(slot);

            if (isValidMove(rc[0], rc[1])) {
                placeMove(rc[0], rc[1], computerSymbol);
                break;
            }
        }
    }

    // UC3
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
            System.out.println("Invalid input. Enter a number from 1 to 9.");
        }
    }

    // UC4
    public static int[] convertSlotToIndex(int slot) {
        int index = slot - 1;
        int row = index / 3;
        int col = index % 3;
        return new int[]{row, col};
    }

    // UC5
    public static boolean isValidMove(int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            System.out.println("Move out of bounds!");
            return false;
        }

        if (board[row][col] != '-') {
            System.out.println("Cell already occupied!");
            return false;
        }

        return true;
    }

    public static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
}