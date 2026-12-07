class Solution {
    public void bfs(int[][] isConnected, boolean[] visited, int start, int n) {
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(start);

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            for (int i = 0; i < n; i++) {
                if (isConnected[curr][i] == 1 && !visited[i]) {
                    queue.add(i);
                    visited[i] = true;
                }
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n];
        int provinces = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                visited[i] = true;
                provinces++;
                bfs(isConnected, visited, i, n);
            }
        }

        return provinces;
    }
}