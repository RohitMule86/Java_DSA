package Ch6AArray;

public class TwoPointerReverseArray {

    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,60,70,80,90};
        int n = arr.length;
        for (int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();

        //Two pointer logic for array reverse
        int i=0, j=n-1;
        while(i<=j){
            swap(arr, i, j);
            i++;
            j--;
        }

        for (int ele: arr){
            System.out.print(ele+" ");
        }
    }
}
