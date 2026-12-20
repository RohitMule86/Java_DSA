package Ch19Stack;

import java.util.Stack;

public class testStack {
    public static void main(String[] args) {
        Stack<Integer> stInitial = new Stack<>();
        stInitial.push(10);
        stInitial.push(20);
        stInitial.push(30);
        stInitial.push(40);
        stInitial.push(50);
        System.out.println(stInitial);

        Stack<Integer> stTemp = new Stack<>();
        while (!stInitial.isEmpty()){
            stTemp.push(stInitial.pop());
        }
        System.out.println(stTemp);

        Stack<Integer> stFinal = new Stack<>();
        while (!stTemp.isEmpty()){
            stFinal.push(stTemp.pop());
        }
        System.out.println(stFinal);
    }
}
