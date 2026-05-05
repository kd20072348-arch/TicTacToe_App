import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    private static char[][] board = new char[3][3];
    private static char playerSymbol;
    private static char computerSymbol;
    private static boolean isPlayerTurn;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        initializeBoard();  // UC1
        tossToDecide();      // UC2

        boolean gameOver = false;

        while (!gameOver) {
            displayBoard();  // UC1

            if (isPlayerTurn) {
                System.out.println("Player's Turn (" + playerSymbol + ")");
                playerMove(scanner); // UC3–UC6

                if (checkWin(playerSymbol)) { // UC7
                    displayBoard();
                    System.out.println("🎉 Player Wins!");
                    gameOver = true;
                }

            } else {
                System.out.println("Computer's Turn (" + computerSymbol + ")");
                computerMove(); // UC7: Computer random move

                if (checkWin(computerSymbol)) { // UC7
                    displayBoard();
                    System.out.println("💻 Computer Wins!");
                    gameOver = true;
                }
            }

            if (!gameOver && checkDraw()) { // UC7
                displayBoard();
                System.out.println("🤝 It's a Draw!");
                gameOver = true;
            }

            isPlayerTurn = !isPlayerTurn; // UC8: alternate turns
        }

        scanner.close();
    }

    // ================= UC1: Board Initialization & Display =================
    public static void initializeBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = '-';
    }

    public static void displayBoard() {
        System.out.println("\nCurrent Board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++)
                System.out.print(board[i][j] + " ");
            System.out.println();
        }
    }

    // ================= UC2: Toss to Decide First Move =================
    public static void tossToDecide() {
        Random rand = new Random();
        if (rand.nextInt(2) == 0) {
            isPlayerTurn = true;
            playerSymbol = 'X';
            computerSymbol = 'O';
            System.out.println("Player starts first with X");
        } else {
            isPlayerTurn = false;
            playerSymbol = 'O';
            computerSymbol = 'X';
            System.out.println("Computer starts first with X");
        }
    }

    // ================= UC3: Accept Player Input =================
    public static int getUserSlot(Scanner scanner) {
        int slot;
        while (true) {
            System.out.print("Enter slot number (1-9): ");
            if (scanner.hasNextInt()) {
                slot = scanner.nextInt();
                if (slot >= 1 && slot <= 9)
                    return slot;
            } else {
                scanner.next();
            }
            System.out.println("Invalid input! Try again.");
        }
    }

    // ================= UC4: Convert Slot to Board Index =================
    public static int[] convertSlotToIndex(int slot) {
        int index = slot - 1;
        return new int[]{index / 3, index % 3};
    }

    // ================= UC5 + UC6: Validate & Place Move =================
    public static boolean isValidMove(int row, int col) {
        if (board[row][col] != '-') {
            System.out.println("Cell already occupied! Try again.");
            return false;
        }
        return true;
    }

    public static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    public static void playerMove(Scanner scanner) {
        while (true) {
            int slot = getUserSlot(scanner);
            int[] rc = convertSlotToIndex(slot);

            if (isValidMove(rc[0], rc[1])) {
                placeMove(rc[0], rc[1], playerSymbol);
                break;
            }
        }
    }

    // ================= UC7: Computer Random Move =================
    public static void computerMove() {
        Random rand = new Random();
        while (true) {
            int slot = rand.nextInt(9) + 1; // random from 1 to 9
            int[] rc = convertSlotToIndex(slot);

            if (isValidMove(rc[0], rc[1])) {
                placeMove(rc[0], rc[1], computerSymbol);
                break;
            }
        }
    }

    // ================= UC7: Win & Draw Detection =================
    public static boolean checkWin(char symbol) {

        // Rows
        for (int i = 0; i < 3; i++)
            if (board[i][0] == symbol &&
                board[i][1] == symbol &&
                board[i][2] == symbol)
                return true;

        // Columns
        for (int j = 0; j < 3; j++)
            if (board[0][j] == symbol &&
                board[1][j] == symbol &&
                board[2][j] == symbol)
                return true;

        // Diagonals
        if (board[0][0] == symbol &&
            board[1][1] == symbol &&
            board[2][2] == symbol)
            return true;

        if (board[0][2] == symbol &&
            board[1][1] == symbol &&
            board[2][0] == symbol)
            return true;

        return false;
    }

    public static boolean checkDraw() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == '-')
                    return false;
        return true;
    }
}