class Solution {
    public long minimumCost(String source, String target,
                            char[] original, char[] changed, int[] cost) {

        // Initialize distance matrix
        long[][] dist = new long[26][26];
        long INF = Long.MAX_VALUE / 2;

        for (int i = 0; i < 26; i++) {
            for (int j = 0; j < 26; j++) {
                dist[i][j] = (i == j) ? 0 : INF;
            }
        }

        // Build the graph (keep minimum cost for duplicate edges)
        for (int i = 0; i < cost.length; i++) {
            int u = original[i] - 'a';
            int v = changed[i] - 'a';

            dist[u][v] = Math.min(dist[u][v], cost[i]);
        }

        // Floyd-Warshall: find minimum conversion cost between all pairs
        for (int k = 0; k < 26; k++) {
            for (int i = 0; i < 26; i++) {
                for (int j = 0; j < 26; j++) {
                    if (dist[i][k] != INF && dist[k][j] != INF) {
                        dist[i][j] = Math.min(
                            dist[i][j],
                            dist[i][k] + dist[k][j]
                        );
                    }
                }
            }
        }

        // Calculate total conversion cost
        long answer = 0;

        for (int i = 0; i < source.length(); i++) {
            int u = source.charAt(i) - 'a';
            int v = target.charAt(i) - 'a';

            if (dist[u][v] == INF) {
                return -1;
            }

            answer += dist[u][v];
        }

        return answer;
    }
}