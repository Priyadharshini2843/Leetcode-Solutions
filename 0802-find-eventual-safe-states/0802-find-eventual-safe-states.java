
class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {

        int n = graph.length;

        int[] indegree = new int[n];

        List<List<Integer>> adj = new ArrayList<>();

        // Create reverse adjacency list
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build reverse graph and calculate indegree
        for (int i = 0; i < n; i++) {
            for (int neighbor : graph[i]) {
                adj.get(neighbor).add(i);
                indegree[i]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();

        // Add terminal nodes (outdegree = 0)
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        List<Integer> ans = new ArrayList<>();

        // BFS
        while (!q.isEmpty()) {

            int node = q.poll();

            ans.add(node);

            for (int neighbor : adj.get(node)) {

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    q.add(neighbor);
                }
            }
        }

        Collections.sort(ans);

        return ans;
    }
}
