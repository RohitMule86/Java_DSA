package Ch24Hashmaps;

import java.util.HashMap;

public class mapsBasic {
    public static void main(String[] args) {
        HashMap<String,Integer> map = new HashMap<>();
        map.put("Prity",76);
        map.put("Himanshu",83);
        map.put("Riya",52);
        map.put("Rohit",22);
        map.put("Rohit",22);
        System.out.println(map);
        System.out.println(map.containsKey("Rohit")); //Key check
        System.out.println(map.containsValue(52)); //Value check
        map.put("Rohit",663);
        System.out.println(map);
        map.put("Madhav",6633);
        System.out.println(map);
        map.put("Aarti",6633); //Duplicate keys can't be there in hashmap but duplicate values can be there
        System.out.println(map.containsValue(76));
        System.out.println(map.size());
        System.out.println(map.get("Rohit")); //Gives value of that key
        System.out.println(map.get(52));

    }
}
