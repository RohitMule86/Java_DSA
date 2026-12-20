package Ch11BasicSorting;

public class testBuubleSort {

    public static void print(int[] arr){
        for(int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }

    public static void swap(int arr[], int i, int j){
        int temp = arr[i];
        arr[i] = arr[i+1];
        arr[i+1] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {5,1,3,4,2};
        int n = arr.length;
        for (int i = 0; i <= n-1; i++) { //Passes
            for (int j = 0; j < n-1; j++) {
                if (arr[j] > arr[j+1]){
                    swap(arr,j,j+1);
                }
            }
        }
        print(arr);
    }
}
