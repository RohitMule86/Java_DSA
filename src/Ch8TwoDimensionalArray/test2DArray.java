package Ch8TwoDimensionalArray;
import java.util.Scanner;
public class test2DArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];

        int m = arr.length;
        int n = arr[0].length;
        System.out.println(m);
        System.out.println(n);
        //Input of 2D Array
        System.out.println("Enter elements for array: ");
        for (int i = 0; i < 3; i++) { //For rows
            for (int j = 0; j < 3; j++) { //For cols
                arr[i][j] = sc.nextInt();
            }
        }
        //Output of 2D Array
        System.out.println("The entered array is: ");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
