package Ch7ArrayList;

import java.util.ArrayList;

public class basicsOfArrayList {
    public static void main(String[] args) {
        //Buili in
        //1. Add - to add ele at particular index or directly at the last
        //2. Get - to print
        //3. Set - to update
        //4.
        ArrayList<Integer> arr = new ArrayList<>();
        //System.out.println(arr.size()); //Initial size
        arr.add(0,10);
        arr.add(1,20);
        arr.add(2,30);
        arr.add(3,40);
        arr.add(4,50);
        arr.add(5,60);

        System.out.println(arr);
        System.out.println(arr.get(0));
        arr.add(900);

        for (int i = 0; i < arr.size(); i++) {
            System.out.print(arr.get(i)+" ");
        }

        //After array gets full, we can't change it
        //System.out.println(arr.size()); //Final size
    }
}
