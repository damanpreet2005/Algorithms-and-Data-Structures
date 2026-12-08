class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int[][] DIRS = {{1,0}, {0,1}, {-1,0}, {0,-1}};
        Queue<int[]> queue = new ArrayDeque<>();
        int n = mat.length;
        int m = mat[0].length;

        // prepare
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (mat[i][j] == 0) {
                    queue.add(new int[]{i, j});
                } else {
                    mat[i][j] = -1;
                }
            }
        }

        // bfs
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            for (int i = 0; i < DIRS.length; i++) {
                int nextR = curr[0] + DIRS[i][0];
                int nextC = curr[1] + DIRS[i][1];

                if (nextR >= 0 && nextR < n && nextC >=0 && nextC < m
                    && mat[nextR][nextC] == -1) {
                        mat[nextR][nextC] = mat[curr[0]][curr[1]] + 1;
                        queue.add(new int[]{nextR, nextC});
                    } 
            }
        }

        return mat;
    }
}