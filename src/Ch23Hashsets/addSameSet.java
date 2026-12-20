package Ch23Hashsets;

import java.util.HashSet;

public class addSameSet {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("Raghav");
        set.add("Riya");
        set.add("Sarra");
        set.add("Vicky");
        set.remove("Riya");
        System.out.println(set);
    }
}
