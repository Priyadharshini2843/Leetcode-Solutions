class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        for(int i=0;i<words.length;i++){
            sb.append(words[i]);
            String st = sb.toString();
        if(st.equals(s)){
                 return true;
        }
        }

          
        return false;
    }
}