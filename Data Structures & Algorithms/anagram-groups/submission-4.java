class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        // Sorting-based HashMap approach - T: O(n * k log k), S: O(n * k)
        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {

            // Convert string to a character array
            char[] chars = str.toCharArray();

            // Sort characters
            Arrays.sort(chars);

            // Generate a unique key for each anagram group
            String key = new String(chars);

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