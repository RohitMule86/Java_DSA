package Ch6AArray;

import java.util.Scanner;

public class sortArrayOf0Sand1S {

    public static void print(int[] arr){
        for(int ele: arr){ //printing by using for each loop
            System.out.print(ele+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1,0,0,1,1,0,0,1,0};
        int n = arr.length;
//        // Method 1
//        int noOfZeroes = 0;
//        for(int i=0; i<n; i++){
//            if(arr[i] == 0) noOfZeroes++;
//        }
//        for(int i=0; i<n; i++){
//            if(i<noOfZeroes) arr[i] = 0;
//            else arr[i] = 1;
//        }
//        print(arr);

        //Method 2
        int i=0, j=n-1;
        while(i<j) {
            if(arr[i] == 0) i++;
            if(arr[j] == 1) j--;
            if(i>j) break;
            if(arr[i] == 1 && arr[j] == 0) {
                arr[i] = 0;
                arr[j] = 1;
                i++;
                j--;
            }
        }
        print(arr);
    }
}