package Ch8TwoDimensionalArray;

public class maxInArray {
    public static void main(String[] args) {
        int[][] arr = {{1,5,6},{2,-9,3},{5,10,3}};
        int mx = Integer.MIN_VALUE;
        int m = arr.length;
        int n = arr[0].length;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                mx = Math.max(mx, arr[i][j]);
            }
        }
        System.out.println(mx);
    }
}
