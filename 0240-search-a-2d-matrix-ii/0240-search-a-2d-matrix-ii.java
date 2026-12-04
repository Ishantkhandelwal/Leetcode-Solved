class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        int r=0;
        int col=matrix[0].length -1;
        while(r<n && col>=0){
            if(matrix[r][col] == target){
                return true;
            }
            if(matrix[r][col]>target){
                col--;
            }else{
                r++;
            }
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna