package Ch24Hashmaps;

import java.util.HashMap;

public class iterateOverHashmap {
    public static void main(String[] args) {
        //By for each loop, keySet() i.e. map.keySet()
        HashMap<String,Integer> map = new HashMap<>();
        map.put("Raghav",76);
        map.put("Himanshu",83);
        map.put("Amritanshu",13);
        map.put("Ayushi",82);
        map.put("Prachi",88);
        System.out.println(map); //This prints directly

        //By using for each loop
        for (String key: map.keySet()){
            System.out.println(key+" "+map.get(key)+" ");
        }
        System.out.println();

        //By using map.values()
        for (int val: map.values()){
            System.out.println(val); //It will also print the duplicate elements
        }
        System.out.println();

        //Object pair printing
        for (Object pair: map.entrySet()){
            System.out.println(pair);
        }
    }
}
