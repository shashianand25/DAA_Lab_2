public class NQueens {

    final int N = 4;

    void printSolution(int[][] board) {

        for (int i = 0; i < N; i++) {

            for (int j = 0; j < N; j++) {

                System.out.print(board[i][j] + " ");
            }

            System.out.println();
        }
    }

    boolean isSafe(int[][] board, int row, int col) {

        int i, j;

        // Check column
        for (i = 0; i < row; i++) {
            if (board[i][col] == 1)
                return false;
        }

        // Upper left diagonal
        for (i = row, j = col; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1)
                return false;
        }

        // Upper right diagonal
        for (i = row, j = col; i >= 0 && j < N; i--, j++) {
            if (board[i][j] == 1)
                return false;
        }

        return true;
    }

    boolean solveNQUtil(int[][] board, int row) {

        if (row == N)
            return true;

        for (int col = 0; col < N; col++) {

            if (isSafe(board, row, col)) {

                board[row][col] = 1;

                if (solveNQUtil(board, row + 1))
                    return true;

                // Backtrack
                board[row][col] = 0;
            }
        }

        return false;
    }

    void solveNQ() {

        int[][] board = new int[N][N];

        if (!solveNQUtil(board, 0)) {
            System.out.println("Solution does not exist");
            return;
        }

        printSolution(board);
    }

    public static void main(String[] args) {

        NQueens q = new NQueens();
        q.solveNQ();
    }
}