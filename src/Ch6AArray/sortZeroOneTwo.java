package Ch6AArray;

public class sortZeroOneTwo
{
    public static void main(String[] args)
    {
        // Also called sort color
        int[] arr = {0, 1, 2, 0, 1, 2, 1, 2, 0, 0};
        int n = arr.length;

//        //Method 1:
//        int noOfZeroes = 0, noOfOnes = 0;
//        // Here we don't need to check for two because it will automatically be sorted at last
//        for(int i = 0; i < n; i++) {
//            if(arr[i] == 0) noOfZeroes++;
//            if(arr[i] == 1) noOfOnes++;
//        }
//
//        for(int i = 0; i < n; i++) {
//            if(i < noOfZeroes) {
//                arr[i] = 0;
//            } else if(i < noOfZeroes + noOfOnes) {
//                arr[i] = 1;
//            } else {
//                arr[i] = 2;
//            }
//        }
//
//        for (int i = 0; i < n; i++) {
//            System.out.print(arr[i] + " ");
//        }
//    }
//}

        //Method 2: Dutch flag algorithm
        int mid = 0, high = n - 1, low = 0;
        while (mid <= high) //When mid goes beyond of i
        {
            if(arr[mid] == 0)
            {
                int temp = arr[mid];
                arr[mid] = arr[low];
                arr[low] = temp;
                low++;
                mid++;
            }
            else if(arr[mid]==1) mid++;
            else
            {
                //arr[mid] == 2
                int temp = arr[mid];
                arr[mid] = arr[high];
                arr[high] = temp;
                high--;
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}