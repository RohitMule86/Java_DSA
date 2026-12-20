package Ch23Hashsets;

import java.util.HashSet;

public class basicSet {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>(); //It is also called as the interface
        //Add
        set.add(20);
        set.add(100);
        set.add(10);
        set.add(-8);
        System.out.println(set); //[20, 100, -8, 10] the values will be split randomly as an in the bag
        set.add(200);
        System.out.println(set);
        //Search -> True or False
        System.out.println(set.contains(50)); //TC -> O(1)
        set.add(50);
        System.out.println(set.contains(50));

        //Search
        System.out.println(set.size());



        Object[] arr = set.toArray(); //Data type should be object bcoz Integer is of the wrapper class
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}
