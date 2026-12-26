package Ch6AArray;

import java.util.Scanner;

public class initializeArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr; // Declaration
        arr = new int[5]; // Initialization
        // Initialising individual elements
        arr[0] = 100;
        arr[1] = 200;
        arr[2] = 300;
        arr[3] = 400;
        arr[4] = 500;
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
