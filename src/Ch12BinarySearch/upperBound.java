package Ch12BinarySearch;

public class upperBound {
    public static void main(String[] args) {
        int[] arr = {10,23,46,46,91,97,97,140,264};
        int n = arr.length;
        int target = 264;
        int ub = n; //upper bound is that it should be bigger only i.e. arr[mid]>target
        int lo = 0, hi = n-1;
        while (lo<=hi){
            int mid = lo + (hi-lo)/2;
            if (arr[mid] > target){
                ub = Math.min(ub,mid);
                hi = mid-1;
            } else lo = mid+1;
        }
        System.out.println("The upper bound of "+target+" is " +ub);
    }
}
