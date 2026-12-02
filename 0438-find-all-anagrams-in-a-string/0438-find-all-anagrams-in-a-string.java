
class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> arr = new ArrayList<>();
        int k = p.length();
        if(k > s.length()) {
            return arr;
        }
        int[] freq1 = new int[26];
        int[] freq2 = new int[26];
        for(int i = 0; i < k; i++) {
            freq1[p.charAt(i) - 'a']++;
        }
        for(int i = 0; i < k; i++) {
            freq2[s.charAt(i) - 'a']++;
        }
        if(Arrays.equals(freq1, freq2)) {
            arr.add(0);
        }
        for(int i = k; i < s.length(); i++) {
            freq2[s.charAt(i-k) - 'a']--;
            freq2[s.charAt(i) - 'a']++;
            if(Arrays.equals(freq1, freq2)) {
                arr.add(i-k+1);
            }
        }
        return arr;
    }
}
