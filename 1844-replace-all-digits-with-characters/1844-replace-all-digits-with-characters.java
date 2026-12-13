class Solution {
    char shift(char ch,int x){
        return (char)(ch+x);
    }
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);

        int n=s.length();

        for(int i=1;i<n;i+=2){
            char ch =s.charAt(i-1);
            int x=s.charAt(i)-'0';

            char result=shift(ch,x);
            sb.setCharAt(i,result);


        }
        return sb.toString();
    }
}