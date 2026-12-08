class Solution {
    public int numEnclaves(int[][] grid) {
        int[][] DIRS = {{1,0}, {0,1}, {-1,0}, {0,-1}};
        Queue<int[]> queue = new  ArrayDeque<>();
        int n = grid.length;
        int m = grid[0].length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if ((i == 0 || i == n - 1 || j == m - 1 || j == 0) && grid[i][j] == 1) {
                    queue.add(new int[]{i, j});
                    grid[i][j] = 2;
                }
            }
        }

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            for (int i = 0; i < 4; i++) {
                int r = curr[0] + DIRS[i][0];
                int c = curr[1] + DIRS[i][1];
                if (r >= 0 && r < n && c >= 0 && c < m
                    && grid[r][c] == 1) {
                        grid[r][c] = 2;
                        queue.add(new int[]{r, c});
                    }
            }
        }

        int count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1) {
                    count++;
                }
            }
        }

        return count;
    }
}