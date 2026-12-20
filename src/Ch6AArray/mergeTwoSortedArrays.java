package Ch6AArray;

public class mergeTwoSortedArrays {
    public static void main(String[] args) {
        int[] a = {11, 33, 42, 71};
        int[] b = {26, 54, 69, 81};
        int[] c = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
        //Merging
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                c[k] = a[i];
                i++;
            } else {
                c[k] = b[j];
                j++;
            }
            k++;
        }

        //M-I
        if (i==a.length){ //Now, take elements from b only
            while (j<b.length){
                c[k] = b[j];
                j++;
                k++;
            }
        }
        if (j==b.length){ //Now, take elements from a only
            while (j<a.length){
                c[k] = a[i];
                i++;
                k++;
            }
        }

        //M-II (Hard)
        // If any elements are left in array 'a'
//        while (i < a.length) { //Now take elements from array 'a' only
//            c[k] = a[i];
//            i++;
//            k++;
//        }
//        // If any elements are left in array 'b'
//        while (j < b.length) { //Now take elements from 'b' only
//            c[k] = b[j];
//            j++;
//            k++;
//        }

        // Printing the merged array
        for (int ele : c) {
            System.out.print(ele + " ");
        }
    }
}
