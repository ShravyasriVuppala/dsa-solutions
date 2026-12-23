class Solution {
    public void gameOfLife(int[][] board) {
        int m = board.length;
        int n = board[0].length;

        // First pass: determine the next state of each cell
        // while preserving its original state
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                int liveNeighbors = countNeighbors(board, i, j);

                // Live cell dies due to underpopulation
                // or overpopulation
                if (board[i][j] == 1 &&
                        (liveNeighbors < 2 || liveNeighbors > 3)) {
                    board[i][j] = -1;
                }

                // Dead cell becomes alive through reproduction
                else if (board[i][j] == 0 && liveNeighbors == 3) {
                    board[i][j] = 2;
                }
            }
        }

        // Second pass: convert temporary states to final states
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = board[i][j] > 0 ? 1 : 0;
            }
        }
    }

    private int countNeighbors(int[][] board, int i, int j) {
        int count = 0;

        // Explore all eight neighboring cells
        for (int r = i - 1; r <= i + 1; r++) {
            for (int c = j - 1; c <= j + 1; c++) {

                // Skip out-of-bounds cells and the current cell
                if (r < 0 || r >= board.length ||
                        c < 0 || c >= board[0].length ||
                        (r == i && c == j)) {
                    continue;
                }

                // Both 1 and -1 represent originally live cells
                if (Math.abs(board[r][c]) == 1) {
                    count++;
                }
            }
        }

        return count;
    }
}