class Solution {
    public int[] countSubTrees(int n, int[][] edges, String labels) {
        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge:edges){
            int u=edge[0];
            int v= edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        int[] ans =new int[n];
        int[] degree = new int[n];

        int[][] freq = new int[n][26];

        for(int i=0;i<n;i++){
            degree[i]=adj.get(i).size();
        }

        Queue<Integer> q =new LinkedList<>();

        for(int i=1;i<n;i++){
            if(degree[i]==1){
                q.offer(i);
            }
        }

        while(!q.isEmpty()){
            int node =q.poll();

            int index=labels.charAt(node)-'a';

            freq[node][index]++;
            ans[node]=freq[node][index];

            for(int neighbor:adj.get(node)){
                if(degree[neighbor]==0){
                    continue;
                }
                                for (int i = 0; i < 26; i++) {
                    freq[neighbor][i] += freq[node][i];
                }

                degree[neighbor]--;

                // Parent becomes a leaf
                if (degree[neighbor] == 1 && neighbor != 0) {
                    q.offer(neighbor);
                }

                // Process root after all children
                if (neighbor == 0 && degree[neighbor] == 0) {
                    int rootIndex = labels.charAt(0) - 'a';
                    freq[0][rootIndex]++;
                    ans[0] = freq[0][rootIndex];
                }
            }
        }

        // Handle single-node tree
        if (n == 1) {
            ans[0] = 1;
        }

        return ans;

        


    }
}