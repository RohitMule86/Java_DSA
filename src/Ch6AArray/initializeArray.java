package Ch6AArray;

public class initializeArray {
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,60,70,80,90,100};
        int n = arr.length;
        System.out.println(n);
        //Output
        System.out.print("Array elements are ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
