package Ch8TwoDimensionalArray;
public class sumOfAllElementsIn2DArray
{
        public static void main(String[] args)
        {
            int[][] arr = {{1,5,6},{2,-9,3},{5,10,3}};
            int mx = Integer.MIN_VALUE;
            int m = arr.length;
            int n = arr[0].length;
            int sum = 0;
            for (int i = 0; i<m; i++)
            {
                for (int j = 0; j<n; j++)
                {
                    mx = Math.max(mx, arr[i][j]);
                    sum += arr[i][j];
                }
            }
            System.out.println("The max element is: "+mx);
            System.out.println("The sum is: "+sum);
        }
}