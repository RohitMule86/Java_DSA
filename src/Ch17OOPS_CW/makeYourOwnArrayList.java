package Ch17OOPS_CW;

import java.util.ArrayList;

public class makeYourOwnArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        System.out.println(arr.size());
        arr.add(4);
        System.out.println(arr.size());
        System.out.println(arr);
    }
}
