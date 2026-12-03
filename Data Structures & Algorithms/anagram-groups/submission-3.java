class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        // Frequency-based HashMap approach - T: O(n * k), S: O(n)
        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            int[] freq = new int[26];

            // Count character frequencies
            for (int i = 0; i < str.length(); i++) {
                freq[str.charAt(i) - 'a']++;
            }

            // Generate a unique key for each anagram group
            String key = Arrays.toString(freq);

            // Create a new group if the key does not exist
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            // Add the original string to its corresponding group
            map.get(key).add(str);
        }

        return new ArrayList<>(map.values());
    }
}