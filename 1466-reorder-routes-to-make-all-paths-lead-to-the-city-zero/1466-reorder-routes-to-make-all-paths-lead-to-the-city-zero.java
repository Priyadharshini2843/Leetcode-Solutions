
import java.util.*;

class Solution {
    public int minReorder(int n, int[][] connections) {

        List<List<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++)
            adj.add(new ArrayList<>());

        for (int[] e : connections) {
            adj.get(e[0]).add(new int[]{e[1], 1});
            adj.get(e[1]).add(new int[]{e[0], 0});
        }

        boolean[] visited = new boolean[n];
        Queue<Integer> q = new LinkedList<>();

        q.add(0);
        visited[0] = true;

        int count = 0;

        while (!q.isEmpty()) {
            int node = q.poll();

            for (int[] e : adj.get(node)) {
                int next = e[0];
                int cost = e[1];

                if (!visited[next]) {
                    visited[next] = true;
                    count += cost;
                    q.add(next);
                }
            }
        }

        return count;
    }
}