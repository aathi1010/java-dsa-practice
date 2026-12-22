class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        int r = matrix.length;
        int c = matrix[0].length;
        int l = 0;
        int h = r-1;

        while(l<h){
            int mid = l+(h-l)/2;

            if(matrix[mid][c-1] >= target){
                h = mid;
            }else{
                l = mid+1;
            }
        }

        int v = l;

        l = 0;
        h = c-1;

        while(l<=h){
            int mid = l+(h-l)/2;

            if(matrix[v][mid] == target){
                return true;
            }else if(matrix[v][mid]>target){
                h = mid-1;
            }else{
                l=mid+1;
            }
        }

        return false;
    }
}
