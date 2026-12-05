
class Solution {

    int[] parent;
    int[] rank;

    public boolean validPath(int n, int[][] edges, int source, int destination) {

        parent = new int[n];
        rank = new int[n];

        // Initially, each vertex is its own parent
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Connect vertices
        for (int[] edge : edges) {
            union(edge[0], edge[1]);
        }

        // Same component means a valid path exists
        return find(source) == find(destination);
    }

    // Find representative of a component
    private int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]); // Path compression
        }

        return parent[x];
    }

    // Merge two components
    private void union(int x, int y) {

        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) {
            return;
        }

        // Union by rank
        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } 
        else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } 
        else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }
}
