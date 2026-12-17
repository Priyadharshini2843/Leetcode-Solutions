
class Solution {
    public int longestCycle(int[] edges) {
        int n = edges.length;

        int[] visited = new int[n];
        int[] distance = new int[n];

        int ans = -1;
        int timer = 1;

        for (int i = 0; i < n; i++) {

            if (visited[i] != 0)
                continue;

            int node = i;
            int dist = 0;

            while (node != -1 && visited[node] == 0) {

                visited[node] = timer;
                distance[node] = dist;

                dist++;

                node = edges[node];
            }

            // Check whether we found a cycle
            if (node != -1 && visited[node] == timer) {
                ans = Math.max(ans, dist - distance[node]);
            }

            timer++;
        }

        return ans;
    }
}
