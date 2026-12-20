package Ch7ArrayList;

import java.util.ArrayList;

public class basicOfArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(6);
        arr.add(0,10);
        arr.add(1,20);
        arr.add(2,30);
        arr.add(3,40);
        arr.add(4,50);
        arr.add(5,60);
        //Accessing and printing by for loop
        for (int i = 0; i < 6; i++) {
            System.out.print(arr.get(i)+" ");
        }
        //Or printing directly
        System.out.println();
        System.out.println(arr);
        System.out.println();
        //Changing by uisng set
        //And accessing by using get
        arr.set(2,365);
        for (int i = 0; i < 6; i++) {
            System.out.print(arr.get(i)+" ");
        }
        System.out.println();
        //Accessing and printing by for loop
        for (int i = 0; i < arr.size(); i++) {
            System.out.print(arr.get(i)+" ");
        }
        System.out.println();

        //To append
        arr.add(1052); //Push back
        //Accessing and printing by for loop
        for (int i = 0; i < arr.size(); i++) {
            System.out.print(arr.get(i)+" ");
        }
    }
}
