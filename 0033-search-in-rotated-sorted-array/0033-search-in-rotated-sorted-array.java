class Solution {
    public int search(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        int mid = 0;

        while(left <= right) {
            mid = left + (right - left) / 2;

            if(target == arr[mid]) return mid;

            //if left is sorted array
            if(arr[left] <= arr[mid]) {
                if (target >= arr[left] && target < arr[mid]) right = mid - 1;
                else left = mid + 1;
            }
            //if right is sorted array
            else {
                if( target > arr[mid] && target <= arr[right]) left = mid + 1;
                else right = mid - 1;
            }
        }

        return -1;
    }
}