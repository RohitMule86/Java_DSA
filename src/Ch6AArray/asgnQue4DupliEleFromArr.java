package Ch6AArray;

import java.util.Arrays;
import java.util.Scanner;

public class asgnQue4DupliEleFromArr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Q.4. WAP to find the duplicate elements from the given array of elements.
        int[] arr = {1,8,9,65,41,25,3,65,85};
        int n = arr.length;
        Arrays.sort(arr);
        for(int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();
        int dupInd = -1;
        for (int i = 0; i < n-1; i++) {
            if (arr[i] == arr[i+1]){
                System.out.println("Duplicate elements is present.");
                dupInd = i;
            }
        }
        System.out.println(dupInd);
    }
}
