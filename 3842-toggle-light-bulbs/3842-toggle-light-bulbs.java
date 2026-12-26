class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        int n=bulbs.size();
        int freq[] = new int[101];

        for(int i=0;i<n;i++){
            int a =bulbs.get(i);
            freq[a]++;
        }
        for(int i=1;i<=100;i++){
            if(freq[i]%2==1){
                ans.add(i);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}