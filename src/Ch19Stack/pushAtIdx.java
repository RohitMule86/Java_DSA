package Ch19Stack;

import java.util.Stack;

public class pushAtIdx {
    public static void main(String[] args) {
        Stack<Integer> stOriginal = new Stack<>();
        stOriginal.push(10);
        stOriginal.push(20);
        stOriginal.push(30);
        stOriginal.push(40);

        System.out.println(stOriginal);

        int newElement = 100;
        int pos = 2;

        Stack<Integer> stTemp = new Stack<>();
        while (stOriginal.size() >= pos){
            stTemp.push(stOriginal.pop());
        }

        System.out.println(stTemp);

        stOriginal.push(newElement);

        while (stTemp.size() > 0){
            stOriginal.push(stTemp.pop());
        }
        System.out.println(stOriginal);
    }
}
