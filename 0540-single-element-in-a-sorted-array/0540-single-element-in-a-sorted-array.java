class Solution {
    public int singleNonDuplicate(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        int mid = 0;

        while(left < right) {
            mid = left + (right - left) / 2;
            //make mid even;
            if( mid % 2 == 1) mid--;

            if(arr[mid] == arr[mid + 1]) left = mid + 2;
            else right = mid;
        }

        return arr[left];
    }
}