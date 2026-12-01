class Solution {
    public boolean isAnagram(String s, String t) {
        
        // Optimized - T: O(n), S: O(1)
        if (s.length() != t.length()) {
            return false;
        }

        int[] freq = new int[26];

        for(char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        for(char ch : t.toCharArray()) {
            freq[ch - 'a']--;
        }

        return Arrays.stream(freq).allMatch(num -> num == 0);

    }
}
