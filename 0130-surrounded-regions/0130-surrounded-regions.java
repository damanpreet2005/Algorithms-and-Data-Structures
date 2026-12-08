class Solution {
    public void solve(char[][] board) {
        int[][] DIRS = {{1,0}, {0,1}, {-1,0}, {0,-1}};
        Queue<int[]> queue = new ArrayDeque<>();
        int n = board.length;
        int m = board[0].length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if ((i == 0 || i == n - 1 || j == 0 ||  j == m - 1) && board[i][j] == 'O') {
                    board[i][j] = '#';
                    queue.add(new int[]{i, j});
                }
            }
        }

        while (!queue.isEmpty()) {
            int[] node = queue.poll();
            for (int i = 0; i < DIRS.length; i++) {
                int nextR = node[0] + DIRS[i][0];
                int nextC = node[1] + DIRS[i][1];
                if (nextR >= 0 && nextR < n && nextC >=0 && nextC < m
                    && board[nextR][nextC] == 'O') {
                        board[nextR][nextC] = '#';
                        queue.add(new int[]{nextR, nextC});
                    }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (board[i][j] == '#') {
                    board[i][j] = 'O';
                } else if (board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
            }
        }
    }
}