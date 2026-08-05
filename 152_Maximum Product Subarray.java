class Solution {
    public int maxProduct(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int maxSoFar = nums[0];
        int currentMax = nums[0];
        int currentMin = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];

            // If the current number is negative, swapping max and min 
            // optimizes choices since (negative * min) becomes the new max.
            if (num < 0) {
                int temp = currentMax;
                currentMax = currentMin;
                currentMin = temp;
            }

            // Decide whether to start a new subarray or continue the existing one
            currentMax = Math.max(num, currentMax * num);
            currentMin = Math.min(num, currentMin * num);

            // Keep track of the highest global product found
            maxSoFar = Math.max(maxSoFar, currentMax);
        }

        return maxSoFar;
    }
}