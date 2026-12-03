
import java.util.*;

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        // 1. Create adjacency list
        List<List<int[]>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        // times[i] = {source, destination, weight}
        for (int[] edge : times) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            adj.get(u).add(new int[]{v, w});
        }

        // 2. Distance array
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[k] = 0;

        // 3. Min Heap: {distance, node}
        PriorityQueue<int[]> pq =
                new PriorityQueue<>((a, b) -> a[0] - b[0]);

        pq.offer(new int[]{0, k});

        // 4. Dijkstra's algorithm
        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            int distance = current[0];
            int node = current[1];

            // Skip outdated entries
            if (distance > dist[node]) {
                continue;
            }

            for (int[] neighbor : adj.get(node)) {

                int nextNode = neighbor[0];
                int weight = neighbor[1];

                int newDistance = distance + weight;

                if (newDistance < dist[nextNode]) {

                    dist[nextNode] = newDistance;

                    pq.offer(new int[]{
                            newDistance, nextNode
                    });
                }
            }
        }

        // 5. Find maximum shortest distance
        int answer = 0;

        for (int i = 1; i <= n; i++) {

            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }

            answer = Math.max(answer, dist[i]);
        }

        return answer;
    }
}
