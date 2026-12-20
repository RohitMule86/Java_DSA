package Ch4Methods;

public class passingArraysToMethods {
    public static void main(String[] args) {
//        int x=5;
//        System.out.println(x);
//        change(x);
        int [] arr = {10, 20, 30, 40};
        System.out.println(arr[0]);
        change(arr);
        System.out.println(arr[0]);
    }

    public static void change(int[] x) {
//        x = 10;
//        System.out.println(x);
        x[0] = 90;
    }
}
