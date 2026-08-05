class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            // Case 1: Minimum is strictly to the right of mid
            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } 
            // Case 2: Minimum is at mid or to the left of mid
            else if (nums[mid] < nums[right]) {
                right = mid;
            } 
            // Case 3: Ambiguity due to duplicate values (nums[mid] == nums[right])
            else {
                right--;
            }
        }

        // Left and right converge on the minimum element
        return nums[left];
    }
}