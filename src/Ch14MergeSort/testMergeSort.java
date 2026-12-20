package Ch14MergeSort;

public class testMergeSort {

    public static void print(int[] a){
        for (int ele: a){
            System.out.print(ele+" ");
        }
        System.out.println();
    }

    public static void merge(int[] a, int[] b, int[] c){
        int i=0, j=0, k=0;
        while (i<a.length && j<b.length){
            if (a[i]<=b[j]) c[k++] = a[i++];
            else c[k++] = b[j++];
        }
        while (j<b.length) c[k++] = b[j++];
        while (i<a.length) c[k++] = a[i++];
    }

    public static void mergeSort(int[] arr){
        int n = arr.length;
        if (n==1) return;

        //Step 1: Create two arrays of n/2 and n-n/2 size.
        int[] a = new int[n/2];
        int[] b = new int[n-n/2];

        //Step 2: Copy paste all the elements
        for (int i = 0; i < n/2; i++) {
            a[i] = arr[i];
        }
        for (int i = 0; i < n-n/2; i++) {
            b[i] = arr[i+n/2];
        }

        //Step 3: Magic i.e. recursion
        mergeSort(a);
        mergeSort(b);

        //Step 4: Merge sorting
        merge(a,b,arr);
    }

    public static void main(String[] args) {
        int[] a = {55,96,74,23,17,89,11,75,52};
        System.out.print("Unsorted array: ");
        print(a);
        mergeSort(a);
        System.out.print("Sorted array: ");
        print(a);
    }
}
