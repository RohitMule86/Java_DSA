package Ch8TwoDimensionalArray;
import java.util.Scanner;
public class outputUsingNestedLoops {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3]; //Decl and mem allo

        int m = arr.length; //No of rows/lines
        int n = arr[0].length; //No of cols that is 0th rows/length means how much of cols are present in the 0th row
        System.out.println(m);
        System.out.println(n);

        //Input of 2D Array
        for (int i = 0; i < 3; i++){ //for rows
            for (int j = 0; j < 3; j++){ //for cols
                arr[i][j] = sc.nextInt();
            }
        }
        // Output for 2D array
//        for(int i=0; i<3; i++){ //for rows
//            for(int j=0; j<3; j++){ //for cols
//                System.out.print(arr[i][j] + " ");
//            }
//            System.out.println();
//        }
    }
}
