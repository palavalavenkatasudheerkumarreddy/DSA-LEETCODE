import java.util.*;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> results = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int r = 0; r < n; r++) {
            Arrays.fill(board[r], '.');
        }

        boolean[] cols = new boolean[n];
        boolean[] mainDiag = new boolean[2 * n]; // row - col + n
        boolean[] antiDiag = new boolean[2 * n]; // row + col

        backtrack(0, n, board, cols, mainDiag, antiDiag, results);
        return results;
    }

    private void backtrack(
            int row,
            int n,
            char[][] board,
            boolean[] cols,
            boolean[] mainDiag,
            boolean[] antiDiag,
            List<List<String>> results
    ) {
        if (row == n) {
            List<String> config = new ArrayList<>(n);
            for (int r = 0; r < n; r++) {
                config.add(new String(board[r]));
            }
            results.add(config);
            return;
        }

        for (int col = 0; col < n; col++) {
            int d1 = row - col + n;
            int d2 = row + col;

            if (cols[col] || mainDiag[d1] || antiDiag[d2]) {
                continue;
            }

            board[row][col] = 'Q';
            cols[col] = mainDiag[d1] = antiDiag[d2] = true;

            backtrack(row + 1, n, board, cols, mainDiag, antiDiag, results);

            board[row][col] = '.';
            cols[col] = mainDiag[d1] = antiDiag[d2] = false;
        }
    }
}