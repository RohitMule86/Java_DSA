package Ch8TwoDimensionalArray;

public class searchA2DMatrixII {
    public static void main(String[] args) {
//        Write an efficient algorithm that searches for a value target in an m x n integer matrix matrix. This matrix has the following properties:
//
//        Integers in each row are sorted in ascending from left to right.
//        Integers in each column are sorted in ascending from top to bottom.
        class Solution {
            public boolean searchMatrix(int[][] arr, int target) {
                int m = arr.length, n = arr[0].length;
                //Time limit exceeded
                //No of iterations/rounds = m*n
                for(int i=0;i<m;i++){
                    for(int j=0;j<n;j++){
                        if(arr[i][j]==target) return true;
                    }
                }
                return false;
            }
        }
    }
}
