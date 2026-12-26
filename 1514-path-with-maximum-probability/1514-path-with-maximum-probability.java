
class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start, int end) {

        // Step 1: Create adjacency list
        List<List<double[]>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            double prob = succProb[i];

            adj.get(u).add(new double[]{v, prob});
            adj.get(v).add(new double[]{u, prob});
        }

        // Step 2: Store maximum probability for each node
        double[] dist = new double[n];
        dist[start] = 1.0;

        // Step 3: Max Heap (highest probability first)
        PriorityQueue<double[]> pq = new PriorityQueue<>(
            (a, b) -> Double.compare(b[1], a[1])
        );

        pq.offer(new double[]{start, 1.0});

        // Step 4: Dijkstra traversal
        while (!pq.isEmpty()) {

            double[] curr = pq.poll();

            int node = (int) curr[0];
            double prob = curr[1];

            // If destination reached
            if (node == end) {
                return prob;
            }

            // Explore neighbours
            for (double[] neighbour : adj.get(node)) {

                int nextNode = (int) neighbour[0];
                double edgeProb = neighbour[1];

                double newProb = prob * edgeProb;

                if (newProb > dist[nextNode]) {

                    dist[nextNode] = newProb;

                    pq.offer(new double[]{nextNode, newProb});
                }
            }
        }

        return 0.0;
    }
}
