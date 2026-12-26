package Ch6AArray;

public class secondLargestElementInArr {
    public static void main(String[] args) {
        int[] arr = {-10,-8,43,-12,-5,56,-3};
        int n = arr.length;
        int mx = Integer.MIN_VALUE;
        for (int i = 1; i < n; i++) {
            // if (arr[i] > mx) mx = arr[i];
            mx = Math.max(mx, arr[i]);
        }
        int smx = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++) {
            if (arr[i] > smx && arr[i] != mx) smx = arr[i];
            // if (arr[i] != mx) smx = Math.max(smx, arr[i]);
        }
        System.out.println("Maximum element: "+mx);
        System.out.println("Second Maximum element: "+smx);
    }
}
