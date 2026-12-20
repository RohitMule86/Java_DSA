package Ch6AArray;
import java.util.Scanner;

public class quesTwoSum
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] array = new int[n];
        System.out.print("Enter the "+n+" elements in the array: ");
        for(int i = 0; i < n; i++)
        {
            array[i] = sc.nextInt();
        }
        System.out.print("Array elements are: ");
        for(int i = 0; i < n; i++)
        {
            System.out.print(array[i] + " ");
        }
        System.out.println();

        System.out.print("Enter a number to check for the doublet: ");
        int x = sc.nextInt();
        int[] ans = new int[2];
        boolean found = false;

        for(int i = 0; i < n; i++)
        {
            for(int j = i + 1; j < n; j++)
            {
                if(array[i] + array[j] == x)
                {
                    ans[0] = i;
                    ans[1] = j;
                    found = true;
                    break;
                }
            }
            if(found)
            {
                break;
            }
        }

        if(found)
        {
            System.out.println("Indices of the elements that sum to " + x + " are: " + ans[0] + " and " + ans[1]);
        }
        else
        {
            System.out.println("No doublet found that sums to " + x);
        }
    }
}
