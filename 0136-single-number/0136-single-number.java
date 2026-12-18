class Solution {
    public int singleNumber(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];

        Arrays.sort(nums);
        for(int i = 1; i < n; i = i + 2) {
            if(!(nums[i - 1] == nums[i])) return nums[i - 1];
        }
        return nums[n - 1];
    }
}