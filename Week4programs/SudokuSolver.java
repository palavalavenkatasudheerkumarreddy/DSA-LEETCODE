class Solution {
    int[] rows = new int[9];
    int[] cols = new int[9];
    int[] boxes = new int[9];

    public void solveSudoku(char[][] board) {
        java.util.List<int[]> empties = new java.util.ArrayList<>();

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char ch = board[r][c];
                if (ch == '.') {
                    empties.add(new int[]{r, c});
                } else {
                    int bit = 1 << (ch - '1');
                    int boxIdx = (r / 3) * 3 + (c / 3);
                    rows[r] |= bit;
                    cols[c] |= bit;
                    boxes[boxIdx] |= bit;
                }
            }
        }

        backtrack(board, empties, 0);
    }

    boolean backtrack(char[][] board, java.util.List<int[]> empties, int idx) {
        if (idx == empties.size()) {
            return true;
        }

        int r = empties.get(idx)[0];
        int c = empties.get(idx)[1];
        int boxIdx = (r / 3) * 3 + (c / 3);
        int used = rows[r] | cols[c] | boxes[boxIdx];

        for (int d = 0; d < 9; d++) {
            int bit = 1 << d;
            if ((used & bit) != 0) continue;

            board[r][c] = (char) ('1' + d);
            rows[r] |= bit;
            cols[c] |= bit;
            boxes[boxIdx] |= bit;

            if (backtrack(board, empties, idx + 1)) {
                return true;
            }

            board[r][c] = '.';
            rows[r] ^= bit;
            cols[c] ^= bit;
            boxes[boxIdx] ^= bit;
        }

        return false;
    }
}