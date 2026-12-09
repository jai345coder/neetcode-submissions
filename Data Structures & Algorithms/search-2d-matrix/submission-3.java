class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }
        
        int n = matrix.length;    // number of rows
        int m = matrix[0].length; // number of columns
        
        int i = n - 1; // start at bottom row
        int j = 0;     // start at first column
        
        while (i >= 0 && j < m) { // Fixed: j must be strictly less than m
            int current = matrix[i][j];
            
            if (current > target) {
                i--; // move up
            } else if (current < target) {
                j++; // move right
            } else {
                return true;
            }
        }
        
        return false;
    }
}

