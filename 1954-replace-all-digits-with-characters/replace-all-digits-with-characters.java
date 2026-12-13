class Solution {
    public String replaceDigits(String s) {
        String sol="";

        for(int i=0;i<s.length();i++){
            if(i%2==0){
                sol += s.charAt(i);

            }else{
                sol += shift(s.charAt(i-1),s.charAt(i)-'0');
            }
        }

        return sol;
    }

    public Character shift(char c,int x){
        return (char)(c+x);
    }
}