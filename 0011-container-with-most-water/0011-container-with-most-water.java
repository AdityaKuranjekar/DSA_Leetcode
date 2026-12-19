class Solution {
    public int maxArea(int[] height) {
        int left = 0, right = height.length - 1;
        int currWater = 0;
        int maxWater = 0;

        while(left < right) {
            currWater = (right - left) * Math.min(height[left], height[right]);
            maxWater = Math.max(currWater, maxWater);

            if(height[left] < height[right]) left++;
            else right--;
        }

        return maxWater;
    }
}