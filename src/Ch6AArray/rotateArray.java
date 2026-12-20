package Ch6AArray;
import java.util.Scanner;
public class rotateArray
{
    public static void main(String[] args)
    {
        // Rotation by k steps
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter "+n+" elements in array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("The input array is: ");
        for (int ele : arr)
        {
            System.out.print(ele + " ");
        }
        System.out.println();
        System.out.print("Enter the number of steps to rotate: ");
        int k = sc.nextInt();
        // Rotate the array
        rotate(arr, k);
        System.out.print("The rotated array is: ");
        for (int ele : arr)
        {
            System.out.print(ele + " ");
        }
    }
    // Method to reverse a portion of the array
    public static void reverse(int[] nums, int i, int j)
    {
        while (i < j)
        {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
    }
    // Method to rotate the array by k steps
    public static void rotate(int[] nums, int k)
    {
        int n = nums.length;
        k = k % n; // Handle cases where k is greater than n
        // Reverse different segments of the array
        reverse(nums, 0, n - k - 1);
        reverse(nums, n - k, n - 1);
        reverse(nums, 0, n - 1);
    }
}
