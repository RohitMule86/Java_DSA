package Ch23Hashsets;

import java.util.HashSet;

public class iterateInHashsets {
    public static void main(String[] args) {

        int[] arr = {4,9,2,6,4,8,1};
        for (int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();


        HashSet<Integer> set = new HashSet<>();
        set.add(20);
        set.add(100);
        set.add(10);
        set.add(-8);
        System.out.println(set);

        for (int ele: set){
            System.out.print(ele+" "); //We can't add/remove simultaneously
        }
        System.out.println();

        set.clear();

        System.out.println(set);

        //The element is unique in the set if we;re adding same ele which is already present in the set then no change will be there
    }
}
