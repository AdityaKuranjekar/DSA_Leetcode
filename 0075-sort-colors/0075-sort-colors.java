class Solution {
    public void sortColors(int[] nums) {
        int low = 0, mid = 0, high = nums.length - 1;

        while (mid <= high) {
            if(nums[mid] == 0) {
                swap(nums, low, mid);
                mid++;
                low++;
            } else if(nums[mid] == 1) {
                mid++;
            } else {
                swap(nums, mid, high);
                high--;
            }
        }
    }

    public static void swap(int[] arr, int e1, int e2) {
        int temp = arr[e1];
        arr[e1] = arr[e2];
        arr[e2] = temp;
    }
}