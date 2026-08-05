class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        // Binary search loop
        while (left < right) {
            int mid = left + (right - left) / 2;

            // If mid element is greater than the rightmost element,
            // the inflection point (minimum) must be to the right of mid.
            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } 
            // If mid element is less than or equal to the rightmost element,
            // the minimum could be mid itself or to its left.
            else {
                right = mid;
            }
        }

        // When left == right, we have found the smallest element
        return nums[left];
    }
}