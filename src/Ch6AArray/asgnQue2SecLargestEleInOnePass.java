package Ch6AArray;

import java.util.Scanner;

public class asgnQue2SecLargestEleInOnePass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Q.2. Find the second largest element in the given Array in one pass.
        int[] arr = {10,20,30,40,50,60,70,80,90};
        int n = arr.length;
        int mx = Integer.MIN_VALUE;
        int smx = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (arr[i] > mx){
                mx = arr[i];
            }
        }
        for (int i = 0; i < n; i++) {
            if (arr[i] > smx && arr[i] != mx){
                smx = arr[i];
            }
        }
        System.out.println(mx);
        System.out.println(smx);
    }
}
