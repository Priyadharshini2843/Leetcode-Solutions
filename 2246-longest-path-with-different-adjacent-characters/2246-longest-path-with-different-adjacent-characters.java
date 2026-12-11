
class Solution {
    int ans = 1;

    public int longestPath(int[] parent, String s) {
        int n = parent.length;

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build adjacency list
        for (int i = 1; i < n; i++) {
            adj.get(parent[i]).add(i);
        }

        dfs(0, adj, s);

        return ans;
    }

    int dfs(int node, List<List<Integer>> adj, String s) {

        int longest = 0;
        int secondLongest = 0;

        for (int child : adj.get(node)) {

            int len = dfs(child, adj, s);

            // Adjacent characters must be different
            if (s.charAt(node) != s.charAt(child)) {

                if (len > longest) {
                    secondLongest = longest;
                    longest = len;
                } 
                else if (len > secondLongest) {
                    secondLongest = len;
                }
            }
        }

        // Combine two longest valid paths
        ans = Math.max(ans, longest + secondLongest + 1);

        // Return longest downward path
        return longest + 1;
    }
}
