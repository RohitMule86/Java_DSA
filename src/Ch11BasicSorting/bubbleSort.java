package Ch11BasicSorting;

public class bubbleSort {

    public static void print(int[] arr){
        for(int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {5,8,1,-3,8,10};
        int n = arr.length;
        print(arr);

        //Bubble sort technique

        //Bubble sort - 1 (Inefficient way bcoz; we're traversing each pass upto the last element)
        //Inefficient
//        for (int x = 0; x <= n-1; x++) { //Passes require for worst case scenario is always n-1 passes.
//            for (int i = 0; i < n-1; i++) { //Instead of using this code 3 times separately. Use this code in an outer loop with condition x<=3.
//                if (arr[i]>arr[i+1]){
//                    int temp = arr[i];
//                    arr[i] = arr[i+1];
//                    arr[i+1] = temp;
//                }
//            } //We need to check how much PASSES we require
//        }
//        print(arr);

        //Bubble sort - 2
//        for (int x = 0; x < n-1; x++) { //Passes require for worst case scenario is always n-1 passes.
//            for (int i = 0; i < n-1-x; i++) { //Instead of using this code 3 times separately. Use this code in an outer loop with condition x<=3.
//                if (arr[i]>arr[i+1]){
//                    int temp = arr[i];
//                    arr[i] = arr[i+1];
//                    arr[i+1] = temp;
//                }
//            } //We need to check how much PASSES we require
//        }
//        print(arr);

        //Bubble sort optimized
        for (int x = 0; x < n-1; x++) { //n-1 passes
            boolean flag = true;
            for (int i = 0; i < n-1-x; i++) { //Decrease x each time
                if (arr[i]>arr[i+1]){
                    int temp = arr[i];
                    arr[i] = arr[i+1];
                    arr[i+1] = temp;
                    flag = false;
                }
            }
            if (flag) break;
        }
        print(arr);
    }
}
