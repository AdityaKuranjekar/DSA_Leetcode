class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int left = 0, right = matrix.length - 1;
        int mid = 0;
        while(left <= right) {
            mid = (left + right) / 2;
            if(matrix[mid][0] <= target &&matrix[mid][matrix[0].length - 1] >= target) break;
            else if (matrix[mid][matrix[0].length - 1] < target ) left = mid + 1;
            else right = mid - 1;
        }
        if(left > right) return false;

        left = 0;
        right = matrix[0].length - 1;
        int mid2 = 0;
        while(left <= right) {
            mid2 = (left + right) / 2;
            if(matrix[mid][mid2] == target ) return true;
            else if (matrix[mid][mid2] < target ) left = mid2 + 1;
            else right = mid2 - 1;
        }

        return false;
    }
}