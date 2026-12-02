
class Solution {
    public int maxVowels(String s, int k) {
        int count = 0;
        for(int i = 0; i < k; i++) {
            char ch = s.charAt(i);

            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        int maxcount = count;
        for(int i = k; i < s.length(); i++) {
            char old = s.charAt(i-k);

            if(old == 'a' || old == 'e' || old == 'i' || old == 'o' || old == 'u') {
                count--;
            }
            char ch = s.charAt(i);

            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
            maxcount = Math.max(maxcount, count);
        }
        return maxcount;
    }
}
