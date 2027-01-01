class Solution {
    public int maxProduct(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
 
        int n = nums.length;
        long prefixProduct = 1;
        long suffixProduct = 1;
        long bestProduct = nums[0];
 
        for (int i = 0; i < n; i++) {
            if (prefixProduct == 0) {
                prefixProduct = 1;
            }
            if (suffixProduct == 0) {
                suffixProduct = 1;
            }

            prefixProduct *= nums[i];
            suffixProduct *= nums[n - 1 - i];
            bestProduct = Math.max(bestProduct, Math.max(prefixProduct, suffixProduct));
        }
 
        return (int)bestProduct;
    }
}