
import java.util.*;

class Solution {
    public int minTime(int n, int[][] edges, List<Boolean> hasApple) {

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build adjacency list
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] parent = new int[n];
        Arrays.fill(parent, -1);

        boolean[] visited = new boolean[n];

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> order = new ArrayList<>();

        // BFS from root 0
        queue.offer(0);
        visited[0] = true;

        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);

            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    parent[neighbor] = node;
                    queue.offer(neighbor);
                }
            }
        }

        int time = 0;
        boolean[] needed = new boolean[n];

        // Process nodes from bottom to top
        for (int i = order.size() - 1; i >= 1; i--) {
            int node = order.get(i);

            if (hasApple.get(node) || needed[node]) {
                int par = parent[node];

                time += 2;
                needed[par] = true;
            }
        }

        return time;
    }
}
