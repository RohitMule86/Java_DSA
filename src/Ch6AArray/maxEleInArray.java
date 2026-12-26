package Ch6AArray;

public class maxEleInArray {
    public static void main(String[] args) {
        int[] arr = {-10,-8,43,-12,-5,56,-3};
        int n = arr.length;
        // Method 1
//        int mx = arr[0];
//        for (int i = 1; i < n; i++) {
//            if (arr[i] > mx) mx = arr[i];
//        }
//        System.out.print("Maximum element: "+mx);

        // Method 2
        int mx = Integer.MIN_VALUE;
        for (int i = 1; i < n; i++) {
            // if (arr[i] > mx) mx = arr[i];
            mx = Math.max(mx, arr[i]);
        }
        System.out.print("Maximum element: "+mx);
    }
}
