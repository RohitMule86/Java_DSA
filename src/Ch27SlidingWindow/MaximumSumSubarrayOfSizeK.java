package Ch27SlidingWindow;

public class MaximumSumSubarrayOfSizeK {
    public static void main(String[] args) {
        int[] arr = {10,20,1,3,-40,80,10};
        int k = 2;
        int maxSum = 0;
        int n = arr.length;
        //Method 1: Brute Force
//        for (int i = 0; i < n-k+1; i++) {
//            int sum = 0;
//            for (int j = i; j <= i+k-1; j++) {
//                sum += arr[j];
//            }
//            maxSum = Math.max(maxSum,sum);
//        }
//        System.out.println(maxSum);

        //Method 2: Sliding Window (Optimized)
        int i=0, j=k-1, sum=0;
        for (int a = 0; a <= k-1; a++) { //O(k)
            sum += arr[a];
        }
        i++; j++;
        while (j<n){ //n-k times
            sum = sum - arr[i-1] + arr[j];
            maxSum = Math.max(maxSum,sum);
            i++; j++;
        }
        System.out.println(maxSum);
    }
}
