
import java.util.*;

class Solution {
    public long countPairs(int n, int[][] edges) {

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

        boolean[] visited = new boolean[n];

        long ans = 0;
        long remaining = n;

        // Find connected components
        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                Queue<Integer> q = new LinkedList<>();
                q.add(i);
                visited[i] = true;

                long count = 0;

                while (!q.isEmpty()) {

                    int node = q.poll();
                    count++;

                    for (int neighbor : adj.get(node)) {

                        if (!visited[neighbor]) {
                            visited[neighbor] = true;
                            q.add(neighbor);
                        }
                    }
                }

                // Count unreachable pairs
                remaining -= count;
                ans += count * remaining;
            }
        }

        return ans;
    }
}
