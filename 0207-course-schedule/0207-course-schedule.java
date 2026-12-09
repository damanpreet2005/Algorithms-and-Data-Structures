class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Queue<Integer> queue = new ArrayDeque<>(); // for seeing who are free to be completed
        List<List<Integer>> adj = new ArrayList<>(); // to see which job needs the element
        int[] inDeg = new int[numCourses]; // number of locks
        int n = prerequisites.length;
        int completed= 0;

        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        // the inDeg and adj list making
        for (int i = 0; i < n; i++) {
            int course = prerequisites[i][0];
            int pre = prerequisites[i][1];
            inDeg[course]++;
            adj.get(pre).add(course);
        }

        // enque all the unlocked courses
        for (int i = 0; i < numCourses; i++) {
            if (inDeg[i] == 0) {
                queue.add(i);
            }
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            completed++;
            List<Integer> connected = adj.get(curr);
            for (int i = 0; i < connected.size(); i++) {
                int node = connected.get(i);
                inDeg[node]--;
                if (inDeg[node] == 0){
                    queue.add(node);
                }
            }
        }

        return (completed == numCourses) ? true : false;
    }
}