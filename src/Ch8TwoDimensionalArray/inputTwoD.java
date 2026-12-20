package Ch8TwoDimensionalArray;

import java.util.Scanner;

public class inputTwoD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the rows for matrix: ");
        int m = sc.nextInt();
        System.out.print("Enter the columns for matrix: ");
        int n = sc.nextInt();
        int[][] arr = new int[m][n];
        System.out.println("Enter row wise elements: ");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j <n ; j++) {
                System.out.print("Enter "+i+j+" element: ");
                arr[i][j] = sc.nextInt();
            }
        }
        //Display
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

        //Output using for each loop
        //Ans: Cannot print using for each loop

        int rows = arr.length; //No of rows
        System.out.println("The number of rows are: "+rows);
        int cols = arr[0].length; //No of cols
        System.out.println("The number of columns are: "+cols);
    }
}
