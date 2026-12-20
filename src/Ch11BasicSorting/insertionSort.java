package Ch11BasicSorting;

public class insertionSort {

    public static void print(int[] arr){
        for(int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }

    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {10,-4,20,7,-6,8};
        int n = arr.length;
        print(arr);

        //Insertion sort
        //Procedure 1: By using inner for loop
        for (int i = 1; i < n; i++) { //n-1 passes  (Note: Single ele is a sorted array)
            for (int j = i; j >= 1 && arr[j] < arr[j-1]; j--) { //Instead of if-else we can give the condition inside the for loop only.
                swap(arr,j,j-1);
            }
        }
        print(arr);

        //Procedure 2: By using inner while loop
        for (int i = 1; i < n; i++) { //n-1 passes
            int j = i;
            while (j>=1 && arr[j] < arr[j-1]){ //We can also apply this condition into the for loop.
                swap(arr,j,j-1);
                j--;
            }
        }
        print(arr);
    }
}
