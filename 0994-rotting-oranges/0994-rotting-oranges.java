class Solution {
    public int orangesRotting(int[][] grid) {
        int[][] DIRS = {{1,0}, {0,1}, {-1,0}, {0,-1}};
        Queue<int[]> queue = new ArrayDeque<>();
        int n = grid.length;
        int m = grid[0].length;
        int minute = 0;
        int fresh = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 2) {
                    queue.add(new int[]{i, j});
                }
                if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        while (!queue.isEmpty() && fresh > 0) {
            int size = queue.size();
            minute++;
            for (int i = 0; i < size; i++) {
                int[] curr = queue.poll();
                for (int j = 0; j < DIRS.length; j++) {
                    int nextRow = curr[0] + DIRS[j][0];
                    int nextCol = curr[1] + DIRS[j][1];
                    if (nextRow >= 0 && nextRow < n && nextCol >=0 && nextCol < m
                        && grid[nextRow][nextCol] == 1) {
                            grid[nextRow][nextCol] = 2;
                            queue.add(new int[]{nextRow,nextCol});
                            fresh--;
                        }
                }
            }
        }

        return fresh == 0 ? minute : -1;
    }
}