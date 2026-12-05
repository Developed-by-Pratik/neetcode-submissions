class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> map = new HashMap<>();

        // Step 1: Frequency counting
        for (int n : nums) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        // Step 2: Extract unique elements
        Integer[] arr = map.keySet().toArray(new Integer[0]);

        // Step 3: Sort by frequency (descending)
        Arrays.sort(arr, (a, b) -> map.get(b) - map.get(a));

        // Step 4: Extract top K elements
        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = arr[i];
        }

        return result;
    }
}