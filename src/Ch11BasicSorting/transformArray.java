package Ch11BasicSorting;

public class transformArray {

    public static void print(int[] arr){
        for(int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
//        Q9 : Given an array with N distinct elements, convert the
//        given array to a form where all elements are in the range
//        from 0 to N-1. The order of elements is the same, i.e., 0 is
//        placed in the place of the smallest element, 1 is placed for
//        the second smallest element, … N-1 is placed for the largest
//        element.
//        40 12 78 34 100 57 23
//        -3 0 -5 -2 -6 -4 -1
//        3 0 5 2 6 4 1

        int[] arr = {40,12,78,34,100,57,23};
        int n = arr.length;
        print(arr);
        int x = 0;
        for (int i = 0; i < n; i++) {
            int min = Integer.MAX_VALUE;
            int mindx = -1;
            for (int j = 0; j < n; j++) {
                if (arr[j]<min && arr[j]>0){
                    min = arr[j];
                    mindx = j;
                }
            }
            arr[mindx] = x;
            x--;
        }
        print(arr);
        for(int i=0; i<n; i++){ //We can only iterate through array from for each loop but we cannot modify the elements.
            arr[i] *= -1;
        }
        print(arr);
    }
}
