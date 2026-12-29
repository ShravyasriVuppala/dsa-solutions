class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int index = 0;
        int len = s.length();
        for(String word : words){
            // Check whether the entire word matches at index
            if(!s.startsWith(word, index)){
                return false;
            }

            // Advance by the length of the matched word
            index += word.length();

            // All characters matched at a word boundary
            if(index == len){
                return true;
            }

        }
        // all words are exhausted, but s is not completely matched
        return false;
    }
}