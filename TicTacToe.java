import java.util.Scanner;
public class TicTacToeNxN {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N;
        while (true) {
            System.out.print("Enter board size (N >= 3): ");
            String input = sc.nextLine();

            try {
                N = Integer.parseInt(input);
                if (N >= 3) break;
                System.out.println("Invalid size. Try again.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }

        char[][] board = new char[N][N];
        initializeBoard(board, N);

        char currentPlayer = 'X';
        int moveCount = 0;

        while (true) {
            printBoard(board, N);

            int row, col;

            // Input validation loop
            while (true) {
                System.out.println("Player " + currentPlayer +
                        ", enter row and column (0 to " + (N - 1) + "): ");
                row = sc.nextInt();
                col = sc.nextInt();

                if (row < 0 || row >= N || col < 0 || col >= N) {
                    System.out.println("Invalid cell. Try again.");
                } else if (board[row][col] != ' ') {
                    System.out.println("Cell already occupied. Try again.");
                } else {
                    break;
                }
            }

            board[row][col] = currentPlayer;
            moveCount++;

            if (checkWin(board, currentPlayer, N)) {
                printBoard(board, N);
                System.out.println("Player " + currentPlayer + " wins!");
                break;
            }

            if (moveCount == N * N) {
                printBoard(board, N);
                System.out.println("Game Draw!");
                break;
            }

            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        sc.close();
    }

    // Initialize board
    static void initializeBoard(char[][] board, int N) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                board[i][j] = ' ';
            }
        }
    }

    // Print board 
   static void printBoard(char[][] board, int N) {
    System.out.println();

    // Top border
    System.out.print("+");
    for (int k = 0; k < N; k++) {
        System.out.print("---+");
    }
    System.out.println();

    for (int i = 0; i < N; i++) {
        // Row content
        System.out.print("|");
        for (int j = 0; j < N; j++) {
            System.out.print(" " + board[i][j] + " |");
        }
        System.out.println();

        // Border after each row
        System.out.print("+");
        for (int k = 0; k < N; k++) {
            System.out.print("---+");
        }
        System.out.println();
    }

    System.out.println();
}

    // Check win condition
    static boolean checkWin(char[][] board, char player, int N) {

        // Rows
        for (int i = 0; i < N; i++) {
            boolean win = true;
            for (int j = 0; j < N; j++) {
                if (board[i][j] != player) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // Columns
        for (int j = 0; j < N; j++) {
            boolean win = true;
            for (int i = 0; i < N; i++) {
                if (board[i][j] != player) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // Main diagonal
        boolean win = true;
        for (int i = 0; i < N; i++) {
            if (board[i][i] != player) {
                win = false;
                break;
            }
        }
        if (win) return true;

        // Anti-diagonal
        win = true;
        for (int i = 0; i < N; i++) {
            if (board[i][N - 1 - i] != player) {
                win = false;
                break;
            }
        }

        return win;
    }
}
