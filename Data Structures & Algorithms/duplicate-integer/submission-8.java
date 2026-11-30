class Solution {
    public boolean hasDuplicate(int[] nums) {
        // optimized - T - O(n) / S - O(n)
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;
    }
}