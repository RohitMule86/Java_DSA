package Ch6AArray;

public class twoPointer {

    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,60,70,80};
        int n = arr.length;
        for(int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();
        //Reverse
        int i = 0, j = n-1; //Can be changed for any part of array
        while (i<=j){
            swap(arr,i,j);
            i++;
            j--;
        }
        for(int ele: arr){
            System.out.print(ele+" ");
        }
    }
}
