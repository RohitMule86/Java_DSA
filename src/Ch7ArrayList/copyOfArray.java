package Ch7ArrayList;

import java.util.Arrays;

public class copyOfArray {
    public static void main(String[] args) {
        int [] arr = {30,10,40,23,89,34};
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
        int[] nums = arr; //it's a shallow copy means just name gets changed and the value is getting changed each time for both array
        //if we change into nums it will also changes in original array
        //nums[0]=70;
        System.out.println(nums[0]); //both gets changed
        System.out.println(arr[0]); //both gets changed
        System.out.println();

        //deep copy
        System.out.println("Deep copy: ");
        int[] brr = Arrays.copyOf(arr, arr.length);
        for(int ele: brr){
            System.out.print(ele+" ");
        }
        brr[0]=70;
        System.out.println(brr[0]);
        System.out.println(arr[0]);

        //another to make deep copy
        int[] crr = new int[arr.length];
        for(int i=0;i<arr.length;i++){
            crr[i] = arr[i]; //entering each element manually
        }
        crr[0] = 100;
        System.out.println(crr[0]);
        System.out.println(arr[0]);
    }
}
