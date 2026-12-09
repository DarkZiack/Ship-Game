import java.util.Random;
import java.util.Scanner;

public class meow3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        char[][] matriu = new char[4][4];

        // Fill the board with water
        for (int i = 0; i < matriu.length; i++) {
            for (int j = 0; j < matriu[i].length; j++) {
                matriu[i][j] = '~';
            }
        }

        // Hidden ship: random row and column
        int shipRow = random.nextInt(4);
        int shipCol = random.nextInt(4);

        int intents = 0;
        boolean guanyat = false;

        while (!guanyat) {
            // Show the board (without the ship)
            System.out.println("\n  A B C D");
            for (int i = 0; i < matriu.length; i++) {
                System.out.print((i + 1) + " ");
                for (int j = 0; j < matriu[i].length; j++) {
                    System.out.print(matriu[i][j] + " ");
                }
                System.out.println();
            }

            System.out.print("Enter a coordinate (e.g. B1, A4): ");
            String input = scanner.nextLine().trim().toUpperCase();

            // Validate the format: letter A-D + number 1-4
            if (input.length() != 2
                    || input.charAt(0) < 'A' || input.charAt(0) > 'D'
                    || input.charAt(1) < '1' || input.charAt(1) > '4') {
                System.out.println("Invalid coordinate. Use a letter A-D and a number 1-4.");
                continue;
            }

            int col = input.charAt(0) - 'A';
            int row = input.charAt(1) - '1';
            intents++;

            if (row == shipRow && col == shipCol) {
                matriu[row][col] = 'V';
                guanyat = true;
                System.out.println(input + " = HIT AND SUNK!");
            } else {
                matriu[row][col] = 'O';
                System.out.println(input + " = WATER");
            }
        }

        // Final board with the ship's position
        System.out.println("\n  A B C D");
        for (int i = 0; i < matriu.length; i++) {
            System.out.print((i + 1) + " ");
            for (int j = 0; j < matriu[i].length; j++) {
                System.out.print(matriu[i][j] + " ");
            }
            System.out.println();
        }

        char letra = (char) ('A' + shipCol);
        System.out.println("The ship was at " + letra + (shipRow + 1));
        System.out.println("Attempts: " + intents);

        scanner.close();
    }
}