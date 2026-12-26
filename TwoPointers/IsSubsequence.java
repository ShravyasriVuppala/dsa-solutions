class Solution {
    public boolean isSubsequence(String s, String t) {

        if (s.equals("")) {
            return true;
        } else if (t.equals("")) {
            return false;
        }

        int i = 0, j = 0;
        int x = s.length();
        int y = t.length();

        while(i < x && j < y){
            if(s.charAt(i) == t.charAt(j)){
                i++;
            }

            j++;

            if(i == x){
                return true;
            }
        }

        return false;
    }
}