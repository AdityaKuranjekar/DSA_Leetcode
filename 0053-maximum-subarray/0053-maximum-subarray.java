class Solution {
    public int maxSubArray(int[] nums) {
        int ms = Integer.MIN_VALUE;
        int cs = 0;
        boolean flag = true;
        for (int num : nums) {
            if (num >= 0) {
                flag = false;
                break;
            }
        }
        if (flag == true) {
            Arrays.sort(nums);
            return nums[nums.length - 1];
        }
        for(int i = 0; i < nums.length; i++) {
            cs += nums[i];
            if(cs < 0) cs = 0;
            ms = Math.max(cs, ms);
        }

        return ms;
    }
}