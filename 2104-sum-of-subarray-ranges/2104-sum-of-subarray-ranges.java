class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long sum=0;
        
        for(int i=0;i<n;i++){
            int x=Integer.MIN_VALUE;
        int y=Integer.MAX_VALUE;
            for(int j=i;j<n;j++){
                 x=Math.max(x,nums[j]);
                 y=Math.min(y,nums[j]);
                 sum+= (long)x-y;
            }

        }
        return (long)sum;
    }
}