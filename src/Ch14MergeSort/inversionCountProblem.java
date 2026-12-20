package Ch14MergeSort;

public class inversionCountProblem {

    static int count;

    public static void print(int[] arr){
        for (int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }

    public static void inversion(int[] a, int[] b){
        int i=0, j=0;
        while (i<a.length && j<b.length){
            if (a[i]>b[j]){
                count += (a.length-i);
                j++;
            }
            else i++;
        }
    }

    //Merge two sorted array code
    public static void merge(int[] a, int[] b, int[] c){
        int i = 0, j = 0, k = 0;
        while(i<a.length && j< b.length){
            if (a[i]<=b[j]){
                c[k] = a[i]; //OR: c[k++] = a[i++]
                i++;
            } else{
                c[k] = b[j]; //OR: c[k++] = b[j++]
                j++;
            }
            k++;
        }
        while (j<b.length)
            c[k++] = b[j++];
        while (i<a.length)
            c[k++] = a[i++];

    }

    public static void mergesort(int[] arr){
        int n = arr.length;
        if(n==1) return; //Base case
        //Create two arrays of n/2 size each
        int[] a = new int[n/2];
        int[] b = new int[n-n/2];
        //Copy-pasting of elements
        for (int i = 0; i < n/2; i++) {
            a[i] = arr[i];
        }
        for (int i = 0; i < n-n/2; i++) {
            b[i] = arr[i+n/2];
        }
        //Magic i.e. Recursion
        mergesort(a);
        mergesort(b);
        inversion(a,b);
        //Merge these 'a' and 'b'
        merge(a,b,arr);
    }

    public static void main(String[] args) {
        int[] arr = {109,33,89,27,60,10,70};
        System.out.print("Unsorted Array: ");
        print(arr);
        mergesort(arr);
        System.out.print("Sorted Array: ");
        print(arr);
        System.out.print("Inversion Count: ");
        System.out.println(count);
    }
}
