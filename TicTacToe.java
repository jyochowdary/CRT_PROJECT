import java.util.Scanner;

public class TicTacToe {
    private char[][] board;
    private static final char PLAYER = 'X';
    private static final char AI = 'O';
    private static final char EMPTY = ' ';

    public TicTacToe() {
        board = new char[3][3];
        initializeBoard();
    }

    // Initialize empty board
    private void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = EMPTY;
            }
        }
    }

    // Display the board
    private void printBoard() {
        System.out.println("\n-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
        System.out.println();
    }

    // Check if there are moves available
    private boolean isMovesLeft() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == EMPTY) {
                    return true;
                }
            }
        }
        return false;
    }

    // Evaluate the board state
    private int evaluate() {
        // Check rows for victory
        for (int row = 0; row < 3; row++) {
            if (board[row][0] == board[row][1] &&
                    board[row][1] == board[row][2]) {
                if (board[row][0] == AI)
                    return 10;
                else if (board[row][0] == PLAYER)
                    return -10;
            }
        }

        // Check columns for victory
        for (int col = 0; col < 3; col++) {
            if (board[0][col] == board[1][col] &&
                    board[1][col] == board[2][col]) {
                if (board[0][col] == AI)
                    return 10;
                else if (board[0][col] == PLAYER)
                    return -10;
            }
        }

        // Check diagonals for victory
        if (board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            if (board[0][0] == AI)
                return 10;
            else if (board[0][0] == PLAYER)
                return -10;
        }

        if (board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            if (board[0][2] == AI)
                return 10;
            else if (board[0][2] == PLAYER)
                return -10;
        }

        // No winner
        return 0;
    }

    // Minimax algorithm with recursion and backtracking
    private int minimax(int depth, boolean isMaximizing) {
        int score = evaluate();

        // If AI wins, return positive score
        if (score == 10)
            return score - depth;

        // If Player wins, return negative score
        if (score == -10)
            return score + depth;

        // If no moves left, it's a tie
        if (!isMovesLeft())
            return 0;

        // Maximizing player (AI)
        if (isMaximizing) {
            int best = Integer.MIN_VALUE;

            // Traverse all cells
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    // Check if cell is empty
                    if (board[i][j] == EMPTY) {
                        // Make the move
                        board[i][j] = AI;

                        // Recursive call
                        best = Math.max(best, minimax(depth + 1, false));

                        // Backtrack - undo the move
                        board[i][j] = EMPTY;
                    }
                }
            }
            return best;
        }
        // Minimizing player (Human)
        else {
            int best = Integer.MAX_VALUE;

            // Traverse all cells
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    // Check if cell is empty
                    if (board[i][j] == EMPTY) {
                        // Make the move
                        board[i][j] = PLAYER;

                        // Recursive call
                        best = Math.min(best, minimax(depth + 1, true));

                        // Backtrack - undo the move
                        board[i][j] = EMPTY;
                    }
                }
            }
            return best;
        }
    }

    // Find the best move for AI
    private int[] findBestMove() {
        int bestVal = Integer.MIN_VALUE;
        int[] bestMove = { -1, -1 };

        // Traverse all cells
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // Check if cell is empty
                if (board[i][j] == EMPTY) {
                    // Make the move
                    board[i][j] = AI;

                    // Compute evaluation function using minimax
                    int moveVal = minimax(0, false);

                    // Backtrack - undo the move
                    board[i][j] = EMPTY;

                    // Update best move if current move is better
                    if (moveVal > bestVal) {
                        bestMove[0] = i;
                        bestMove[1] = j;
                        bestVal = moveVal;
                    }
                }
            }
        }

        return bestMove;
    }

    // Check if game is over
    private boolean isGameOver() {
        return evaluate() != 0 || !isMovesLeft();
    }

    // Play the game
    @SuppressWarnings("ConvertToTryWithResources")
    public void play() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Tic Tac Toe with Minimax AI ===");
        System.out.println("You are X, AI is O");
        System.out.println("Enter row and column (0-2) separated by space");

        printBoard();

        while (!isGameOver()) {
            // Player's turn
            System.out.print("Your move (row col): ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            if (row < 0 || row > 2 || col < 0 || col > 2 || board[row][col] != EMPTY) {
                System.out.println("Invalid move! Try again.");
                continue;
            }

            board[row][col] = PLAYER;
            printBoard();

            if (isGameOver())
                break;

            // AI's turn
            System.out.println("AI is thinking...");
            int[] bestMove = findBestMove();
            board[bestMove[0]][bestMove[1]] = AI;
            System.out.println("AI played: " + bestMove[0] + " " + bestMove[1]);
            printBoard();
        }

        // Game result
        int result = evaluate();
        switch (result) {
            case 10 -> System.out.println("AI wins!");
            case -10 -> System.out.println("You win!");
            default -> System.out.println("It's a draw!");
        }

        scanner.close();
    }

    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();
        game.play();
    }

    public char[][] getBoard() {
        return board;
    }

    public void setBoard(char[][] board) {
        this.board = board;
    }
}