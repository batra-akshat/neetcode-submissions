class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int lo = 0, hi = n-1;
        if(nums.length == 1) {
            return nums[0];
        }
        while (lo < hi) {
            int mid = (lo +hi)/2;
            if(nums[lo] <= nums[mid] && nums[mid] <= nums[hi]) {
                hi = mid-1;
            } else if (nums[lo] <= nums[mid] && nums[mid] >= nums[hi]){
                lo = mid+1;
            } else {
                hi = mid;
            }
        }
        return nums[lo];
    }
}