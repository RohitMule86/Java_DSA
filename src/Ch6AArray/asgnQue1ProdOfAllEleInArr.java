package Ch6AArray;

import java.util.Scanner;

public class asgnQue1ProdOfAllEleInArr {

    public static int productOfAll(int [] x){
        int product = 1;
        for (int i = 0; i < x.length; i++) {
            product *= x[i];
        }
        return product;
    }

    public static void main(String[] args) {
        //Q.1. Calculate the product of all the elements in the given array.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size for array: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.print("Enter elements in an array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("The elements of array are ");
        for(int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();
        int result = productOfAll(arr);
        System.out.print("The product of all elements of the array is "+result+".");
    }
}
