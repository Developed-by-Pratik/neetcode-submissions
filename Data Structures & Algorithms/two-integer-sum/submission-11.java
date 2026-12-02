class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        // Brute-force approach - T: O(n²), S: O(1)
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[] {i, j};
                }
            }
        }

        return new int[0];
        
    }
}
