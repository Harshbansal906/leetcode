class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder str = new StringBuilder();

        int left = 0;
        int right = 0;

        while(left < word1.length() && right < word2.length()) {
            str.append(word1.charAt(left));
            str.append(word2.charAt(right));

            left++;
            right++;
        }

        while(left < word1.length()) {
            str.append(word1.charAt(left));
            left++;
        }

        while(right < word2.length()) {
            str.append(word2.charAt(right));
            right++;
        }

        return str.toString();
    }
}