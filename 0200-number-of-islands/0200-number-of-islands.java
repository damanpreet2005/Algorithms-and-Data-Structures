class Solution {
    public static final int[][] DIRS = {{1,0}, {0,1}, {-1,0}, {0,-1}};

    public void bfs(int row, int col, boolean[][] vis, char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        vis[row][col] = true;
        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{row, col});

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] node = queue.poll();
                for (int j = 0; j < 4; j++) {

                    int nextRow = node[0] + DIRS[j][0];
                    int nextCol = node[1] + DIRS[j][1];

                    if (nextRow >= 0 && nextRow < n && nextCol >= 0 && nextCol < m 
                        && grid[nextRow][nextCol] == '1' && !vis[nextRow][nextCol]) {

                        queue.add(new int[]{nextRow, nextCol});
                        vis[nextRow][nextCol] = true;

                    }
                }
            }
        }
    }

    public int numIslands(char[][] grid) {
        int row = grid.length;
        int col = grid[0].length;

        boolean[][] vis = new boolean[row][col];
        int islands = 0;

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (grid[i][j] == '1' && !vis[i][j]) {
                    islands++;
                    bfs(i, j, vis, grid);
                }
            }
        }

        return islands;
    }
}