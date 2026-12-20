package Ch19Stack;

import java.util.Stack;

public class displayStackRecur {

    public static void disRevRecu(Stack<Integer> st){
        if (st.isEmpty()) return;
        int top = st.pop();
        disRevRecu(st); //Call
        System.out.print(top+" "); //Work
        st.push(top);
    }

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        disRevRecu(st);
    }
}
