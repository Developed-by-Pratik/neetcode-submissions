class Solution {
    public boolean hasDuplicate(int[] nums) {

        // brute - T - O(n^2) / S - O(1)
        /*
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    return true;
                }
            }
        }
        return false;
        */

        // optimized - T - O(n) / S - O(n)
        /*
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;
        */

        // Two Pointer - T - O(n log n) / S - O(1)
        Arrays.sort(nums);
        for(int i = 0; i < nums.length - 1; i++) {
            if(nums[i] ==  nums[i+1])  {
                return true;
            }
        }
        return false;

    }
}