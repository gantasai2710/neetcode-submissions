class Solution {
    public void sortColors(int[] nums) {
        int i = 0, k = nums.length - 1, l = 0;
        while (l <= k) {
            if (nums[l] == 0) {
                nums[l] = nums[i];
                nums[i] = 0;
                i++;
                l++;
            } else if (nums[l] == 2) {
                nums[l] = nums[k];
                nums[k] = 2;
                k--;
            } else {
                l++;
            }
        }
    }
}