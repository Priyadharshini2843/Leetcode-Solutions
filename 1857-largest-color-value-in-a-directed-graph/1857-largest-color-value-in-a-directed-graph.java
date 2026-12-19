class Solution {
    public int largestPathValue(String colors, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
int n=colors.length();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[n];
        for(int[] edge:edges){
            int u=edge[0];
            int v=edge[1];
            adj.get(u).add(v);
            indegree[v]++;
        }
        int dp[][] = new int[n][26];

        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<n;i++){
            if(indegree[i]==0)
            q.offer(i);
            dp[i][colors.charAt(i)-'a']=1;
        }
        int process=0;
        int ans=0;

        while(!q.isEmpty()){
            int u=q.poll();
            process++;

            for(int c=0;c<26;c++){
                ans=Math.max(ans,dp[u][c]);
            }

            for (int v : adj.get(u)) {
                for (int c = 0; c < 26; c++) {
                    int currentColor = colors.charAt(v) - 'a';
                    dp[v][c] = Math.max(
                        dp[v][c],
                        dp[u][c] + (c == currentColor ? 1 : 0)
                    );

        }
        indegree[v]--;
        if(indegree[v]==0){
            q.offer(v);
        }
            }
        }
        if(process!=n){
            return -1;
        }
        return ans;

    }
}