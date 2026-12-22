class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
int n=s.length();
        for(int i=0;i<n;i++){
            freq[s.charAt(i)-'a']++;
        }
        List<Integer>  list = new ArrayList<>();

        for(int i=0;i<26;i++){
            if(freq[i]>0){
                list.add(freq[i]);
            }
        }
        if(list.size()<=k){
            return 0;
        }

        Collections.sort(list);

        int dele=0;
        int remove=list.size()-k;

        for(int i=0;i<remove;i++){
            dele+=list.get(i);
        }
        return dele;
    }
}