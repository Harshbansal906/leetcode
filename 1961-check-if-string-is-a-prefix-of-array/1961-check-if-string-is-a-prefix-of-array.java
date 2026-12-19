class Solution {
    public boolean isPrefixString(String s, String[] words) {

        String result = "";

        for(int i = 0; i < words.length; i++) {

            result += words[i];

            if(result.length() == s.length()) {
                return result.equals(s);
            }

            if(result.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}