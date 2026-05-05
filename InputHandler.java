import java.util.Scanner;

public class InputHandler {

    private Scanner scanner;

    public InputHandler() {
        scanner = new Scanner(System.in);
    }

    /**
     * Prompts the user to enter a slot (1–9) and returns the validated choice.
     */
    public int getUserSlot() {
        int slot = -1;
        while (true) {
            System.out.print("Enter a slot number (1-9): ");
            if (scanner.hasNextInt()) {
                slot = scanner.nextInt();
                if (slot >= 1 && slot <= 9) {
                    break; // valid input
                }
            } else {
                scanner.next(); // consume invalid text
            }
            System.out.println("Invalid input. Please enter a number from 1 to 9.");
        }
        return slot;
    }
}