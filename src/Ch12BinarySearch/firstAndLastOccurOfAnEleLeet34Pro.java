package Ch12BinarySearch;

public class firstAndLastOccurOfAnEleLeet34Pro
{
        public int[] searchRange(int[] arr, int target)
        {
            int[] ans = {-1, -1};
            int n = arr.length;

            // First, check if the element is present using binary search
            int lo = 0, hi = n - 1;
            boolean flag = false; // False means not present
            while (lo <= hi)
            {
                int mid = lo + (hi - lo) / 2;
                if (arr[mid] == target)
                {
                    flag = true;
                    break;
                }
                else if (arr[mid] > target) hi = mid - 1;
                else lo = mid + 1;
            }
            if (!flag) return ans;

            // Now find the lower bound (first occurrence)
            lo = 0; hi = n - 1;
            int lb = -1;
            while (lo <= hi)
            {
                int mid = lo + (hi - lo) / 2;
                if (arr[mid] == target)
                {
                    lb = mid;
                    hi = mid - 1; // Continue searching in the left part
                } else if (arr[mid] > target) hi = mid - 1;
                else lo = mid + 1;
            }
            ans[0] = lb;

            // Now find the upper bound (last occurrence)
            lo = 0; hi = n - 1;
            int ub = -1;
            while (lo <= hi)
            {
                int mid = lo + (hi - lo) / 2;
                if (arr[mid] == target)
                {
                    ub = mid;
                    lo = mid + 1; // Continue searching in the right part
                } else if (arr[mid] > target) hi = mid - 1;
                else lo = mid + 1;
            }
            ans[1] = ub;

            return ans;
        }

    public static void main(String[] args) {
        // Correctly instantiate the class
        Ch12BinarySearch.firstAndLastOccurOfAnEleLeet34Pro solution = new Ch12BinarySearch.firstAndLastOccurOfAnEleLeet34Pro();

        // Example array and target
        int[] arr = {10, 20, 20, 20, 20, 23, 46, 46, 91, 97, 97, 140, 264};
        int target = 20;

        // Call the searchRange method
        int[] result = solution.searchRange(arr, target);

        // Print the result
        System.out.println("First Occurrence: " + result[0]);
        System.out.println("Last Occurrence: " + result[1]);
    }

}
