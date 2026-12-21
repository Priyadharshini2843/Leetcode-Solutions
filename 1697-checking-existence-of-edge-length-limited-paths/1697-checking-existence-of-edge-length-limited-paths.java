import java.util.*;

class Solution {

    int[] parent;
    int[] rank;

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    void union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px == py) return;

        if (rank[px] < rank[py]) {
            parent[px] = py;
        }
        else if (rank[px] > rank[py]) {
            parent[py] = px;
        }
        else {
            parent[py] = px;
            rank[px]++;
        }
    }

    public boolean[] distanceLimitedPathsExist(
        int n, int[][] edgeList, int[][] queries) {

        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        Arrays.sort(edgeList,
            (a, b) -> Integer.compare(a[2], b[2]));

        int[][] q = new int[queries.length][4];

        for (int i = 0; i < queries.length; i++) {
            q[i][0] = queries[i][0];
            q[i][1] = queries[i][1];
            q[i][2] = queries[i][2];
            q[i][3] = i;
        }

        Arrays.sort(q,
            (a, b) -> Integer.compare(a[2], b[2]));

        boolean[] ans = new boolean[queries.length];

        int j = 0;

        for (int i = 0; i < q.length; i++) {

            int u = q[i][0];
            int v = q[i][1];
            int limit = q[i][2];
            int idx = q[i][3];

            while (j < edgeList.length &&
                   edgeList[j][2] < limit) {

                union(edgeList[j][0], edgeList[j][1]);
                j++;
            }

            ans[idx] = find(u) == find(v);
        }

        return ans;
    }
}