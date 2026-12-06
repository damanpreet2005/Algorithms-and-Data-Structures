class Solution {
    public static int[][] DIRS = {{1,0}, {0,1}, {-1,0}, {0,-1}};

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int n = image.length;
        int m = image[0].length;
        int temp = image[sr][sc];
        Queue<int[]> queue = new ArrayDeque<>();
        if (image[sr][sc] != color) {
            queue.add(new int[]{sr, sc});;
            image[sr][sc] = color;
        }

        while (!queue.isEmpty()) {
            int[] node = queue.poll();

            for (int[] dir : DIRS) {
                int nextRow = node[0] + dir[0];
                int nextCol = node[1] + dir[1];
                if (nextRow < n && nextCol < m && nextRow >= 0 && nextCol >= 0 
                    && image[nextRow][nextCol] == temp) {
                        queue.add(new int[]{nextRow, nextCol});
                        image[nextRow][nextCol] = color;
                }
            }
        }

        return image; 
    }
}