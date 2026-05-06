import java.util.Scanner;

public class GameLoop {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create board
        char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };

        char currentPlayer = 'X';
        int moves = 0;

        // Continuous game loop
        while(true) {

            // Print board
            printBoard(board);

            // Player turn
            System.out.println("Player " + currentPlayer + " turn");

            // Input row and column
            System.out.print("Enter row (0-2): ");
            int row = sc.nextInt();

            System.out.print("Enter column (0-2): ");
            int col = sc.nextInt();

            // Check valid move
            if(board[row][col] == ' ') {

                board[row][col] = currentPlayer;

                moves++;

                // Check win
                if(checkWin(board, currentPlayer)) {

                    printBoard(board);

                    System.out.println("Player " + currentPlayer + " Wins!");

                    break;
                }

                // Check draw
                if(moves == 9) {

                    printBoard(board);

                    System.out.println("Match Draw!");

                    break;
                }

                // Switch player
                if(currentPlayer == 'X') {

                    currentPlayer = 'O';

                } else {

                    currentPlayer = 'X';
                }

            } else {

                System.out.println("Cell already occupied!");
            }
        }

        sc.close();
    }

    // Print board
    public static void printBoard(char[][] board) {

        System.out.println();

        for(int i = 0; i < 3; i++) {

            for(int j = 0; j < 3; j++) {

                System.out.print(board[i][j] + " ");
            }

            System.out.println();
        }

        System.out.println();
    }

    // Check win
    public static boolean checkWin(char[][] board, char player) {

        // Rows
        for(int i = 0; i < 3; i++) {

            if(board[i][0] == player &&
               board[i][1] == player &&
               board[i][2] == player) {

                return true;
            }
        }

        // Columns
        for(int j = 0; j < 3; j++) {

            if(board[0][j] == player &&
               board[1][j] == player &&
               board[2][j] == player) {

                return true;
            }
        }

        // Diagonal
        if(board[0][0] == player &&
           board[1][1] == player &&
           board[2][2] == player) {

            return true;
        }

        // Reverse diagonal
        if(board[0][2] == player &&
           board[1][1] == player &&
           board[2][0] == player) {

            return true;
        }

        return false;
    }
}