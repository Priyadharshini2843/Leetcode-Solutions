
import java.util.*;

class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {

        // Build an undirected graph
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : dislikes) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        // 0 = unvisited, 1 = group 1, -1 = group 2
        int[] color = new int[n + 1];

        // Handle disconnected components
        for (int i = 1; i <= n; i++) {

            if (color[i] != 0) {
                continue;
            }

            Queue<Integer> queue = new LinkedList<>();
            queue.offer(i);
            color[i] = 1;

            while (!queue.isEmpty()) {

                int node = queue.poll();

                for (int neighbor : adj.get(node)) {

                    // Adjacent people cannot be in the same group
                    if (color[neighbor] == color[node]) {
                        return false;
                    }

                    // Assign the opposite group
                    if (color[neighbor] == 0) {
                        color[neighbor] = -color[node];
                        queue.offer(neighbor);
                    }
                }
            }
        }

        return true;
    }
}
