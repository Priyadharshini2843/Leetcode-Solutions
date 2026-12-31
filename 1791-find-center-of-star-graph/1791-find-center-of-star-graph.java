class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length;
        int[] indegree = new int[n+2];

        for(int[] edge:edges ){
            int u=edge[0];
            int v=edge[1];
        indegree[u]++;
        indegree[v]++;
            
        }
        for(int i=1;i<=n+1;i++){
            if(indegree[i]==n){
                return i;
            }
        }
        return 1;
    }
}