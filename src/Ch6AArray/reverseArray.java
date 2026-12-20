package Ch6AArray;
import java.util.Scanner;
public class reverseArray
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array to reverse it: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter "+n+" elements in array: ");
        for (int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.print("The input array is ");
        for(int ele: arr)
        {
            System.out.print(ele + " ");
        }
        System.out.println();
        //Reverse
        //Method 1
//        for(int i=0; i<n/2; i++)
//        {
//            int j = n-1-i;
//            int temp = arr[i];
//            arr[i] = arr[j];
//            arr[j] = temp;
//        }
//        System.out.print("The reversed array is ");
//        for(int ele: arr)
//        {
//            System.out.print(ele + " ");
//        }

        //Method 2
//        int i=0, j=n-1;
//        while(i<=j)
//        {
//            int temp = arr[i];
//            arr[i] = arr[j];
//            arr[j] = temp;
//            i++;
//            j--;
//        }
//        System.out.print("The reversed array is ");
//        for(int ele: arr)
//        {
//            System.out.print(ele + " ");
//        }

        //Method 3(By using method)
        int i=0, j=n-1;
        while(i<=j)
        {
            swap(arr,i,j);
            i++;
            j--;
        }
        System.out.print("The reversed array is ");
        for(int ele: arr)
        {
            System.out.print(ele + " ");
        }
    }
    public static void swap (int[] arr, int i, int j)
    {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
