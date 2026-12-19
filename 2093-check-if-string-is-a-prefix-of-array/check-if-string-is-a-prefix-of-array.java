class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String ss="";
        for(String i: words){
            ss+=i;

            if (ss.equals(s)) {
                return true;
            }

            if (ss.length() > s.length()) {
                return false;
            }
        }
       

        return false;
    }
}