package Arrays;

class Solution {
    public int searchInsert(int[] nums, int target) {
        
        int l=0, r=nums.length-1;
        if(nums[r] < target) return r+1;

        int m = 0;
        while(l<r) {
            m = l+(r-l)/2;
            if(nums[m] == target) return m;
            else if (nums[m] > target) r=m;
            else l=m+1;
        }
        
        return nums[l] < target ? l+1: l;
    }
}
