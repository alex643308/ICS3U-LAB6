import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        String[][] board = {
                {" ", " ", " "},
                {" ", " ", " "},
                {" ", " ", " "},
        };
        Scanner scanner = new Scanner(System.in);
        String currentPlayer = "X";
        int moves = 0;
        boolean gameover = false;
        while (!gameover) {
            System.out.println("-------------");
            for (int i = 0; i < 3; i++) {
                System.out.println("| ");
                for (int j = 0; j < 3; j++) {
                    String cell = board[i][j];
                    System.out.print((cell.isEmpty() ? " " : cell) + " | ");
                }
                System.out.println();
                System.out.println("-------------");
            }
            System.out.println("player " + currentPlayer + " please input row(0,1,2) and column(0,1,2):");
            int row = scanner.nextInt();
            int col = scanner.nextInt();
            if (row < 0 || row > 2 || col < 0 || col > 2 || board[row][col].isEmpty()) {
                System.out.println("invaid, try again.");
                continue;
            }
            board[row][col] = currentPlayer;
            moves++;
            if (
                    (board[0][0] == currentPlayer && board[0][1] == currentPlayer && board[0][2] == currentPlayer) || // row 0
                            (board[1][0] == currentPlayer && board[1][1] == currentPlayer && board[1][2] == currentPlayer) ||
                            (board[2][0] == currentPlayer && board[2][1] == currentPlayer && board[2][2] == currentPlayer) ||
                            (board[0][0] == currentPlayer && board[1][0] == currentPlayer && board[2][0] == currentPlayer) ||
                            (board[0][1] == currentPlayer && board[1][1] == currentPlayer && board[2][1] == currentPlayer) ||
                            (board[0][2] == currentPlayer && board[1][2] == currentPlayer && board[2][2] == currentPlayer) ||
                            (board[0][0] == currentPlayer && board[1][1] == currentPlayer && board[2][2] == currentPlayer) ||
                            (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer)) {
                System.out.println("player " + currentPlayer + " wins.");
                gameover = true;
            } else if (moves == 9) {
                System.out.println("Its a draw");
                gameover = true;
            } else {
                currentPlayer = currentPlayer.equals("X") ? "O" : "X";
            }
        }
        scanner.close();
    }
}