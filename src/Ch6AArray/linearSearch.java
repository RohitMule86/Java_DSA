package Ch6AArray;
import java.util.Scanner;
public class linearSearch {
    public static void main(String[] args) {
        // Q. Find the element 'x' in an array. Take array and x as input
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size for array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter an element from this array to search for: ");
        int x = sc.nextInt();
        boolean flag = false;
        int pos = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == x){
                pos = i+1;
                flag = true;
                break;
            }
        }
        if (flag) System.out.println("Element found at position "+pos+".");
        else System.out.println("Element not found.");
        sc.close(); //Used to avoid the resource leakage
    }
}
