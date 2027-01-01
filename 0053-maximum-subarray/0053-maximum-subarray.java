class Solution {
    public int maxSubArray(int[] nums) {
        int ms = Integer.MIN_VALUE;
        int cs = 0;
        int e = nums[0];
        for(int i = 1; i < nums.length; i++) {
            e = Math.max(nums[i], e);
        }
        if(e < 0) return e;

        for(int i = 0; i < nums.length; i++) {
            cs += nums[i];
            if(cs < 0) cs = 0;
            ms = Math.max(cs, ms);
        }

        return ms;
    }
}