import java.awt.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        char currentPlayer = 'X';

        Scanner scanner = new Scanner(System.in);

        char[][] board = new char[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        // to update commit

        boolean gameEnded = false;

        System.out.println("Game booting up!");
        Thread.sleep(750);
        System.out.println("...");
        Toolkit.getDefaultToolkit().beep();
        Thread.sleep(750);
        System.out.println("..");
        Toolkit.getDefaultToolkit().beep();
        Thread.sleep(750);
        System.out.println(".");
        Toolkit.getDefaultToolkit().beep();
        Thread.sleep(750);
        System.out.println("");

        while (!gameEnded) {

            printBoard(board);

            System.out.println("Player " + currentPlayer + "'s turn.");

            System.out.println("Enter a row (1, 2, or 3).");
            int row = scanner.nextInt() - 1;

            System.out.println("Enter a column (1, 2, or 3).");
            int col = scanner.nextInt() - 1;

            if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == '-') {

                board[row][col] = currentPlayer;

                if (hasWon(board, currentPlayer)) {

                    gameEnded = true;

                    printBoard(board);

                    System.out.println("Player " + currentPlayer + " has won!");

                } else {

                    if (currentPlayer == 'X') {
                        currentPlayer = 'O';

                    } else {

                        currentPlayer = 'X';
                    }
                }

            } else {
                System.out.println("This move is not valid.");
            }
        }
    }

    public static void printBoard(char[][] board) {

        System.out.println("Game Board:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static boolean hasWon(char[][] board, char player) {

        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
            return true;
            }
        }

        for (int j = 0; j < 3; j++) {
            if (board[0][j] == player && board[1][j] == player && board[2][j] == player) {
                return true;
            }
        }

        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            return true;
        }

        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            return true;
        }

        return false;
    }
}




